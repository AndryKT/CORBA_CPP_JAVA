#include <iostream>
#include <memory>
#include <vector>
#include <map>
#include <string>
#include <algorithm>

#include "Communication.hh"
#include "../../db/Connection.hh"

#include <cppconn/connection.h>
#include <cppconn/statement.h>
#include <cppconn/prepared_statement.h>
#include <cppconn/resultset.h>
#include <cppconn/metadata.h>
#include <cppconn/exception.h>

class CppServiceImpl : public POA_Communication::CppService
{
private:
    // Structure locale C++ pour faciliter la manipulation interne
    struct EtudiantLocal
    {
        int id;
        std::string nom;
        std::string prenom;
        std::string identifiant;
    };

    struct NoteEtudiantLocal
    {
        EtudiantLocal etudiant;
        double note;
    };

    struct InformationEtudiantMatieresLocal
    {
        EtudiantLocal etudiant;
        std::vector<std::string> cours;
    };

public:
    char *messageFromJava(const char *message) override
    {
        std::cout << "Message reçu de Java : " << message << std::endl;
        const char *response = "Bonjour Java, réponse envoyée depuis C++ !";
        return CORBA::string_dup(response);
    }

    void insererListeVoiture(const Communication::ListeVoitures &listeVoitures) override
    {
        std::unique_ptr<sql::Connection> con = Connection::connecterMySQL();
        if (!con)
        {
            std::cerr << "[Erreur DB] Connexion à la base de données inexistante." << std::endl;
            return;
        }

        if (listeVoitures.length() == 0)
        {
            std::cout << "[Info DB] La liste de voitures est vide, rien à insérer." << std::endl;
            return;
        }

        try
        {
            std::unique_ptr<sql::PreparedStatement> pstmt(
                con->prepareStatement(
                    "INSERT INTO voiture (marque, modele, annee, couleur, prix) VALUES (?, ?, ?, ?, ?)"));

            for (CORBA::ULong i = 0; i < listeVoitures.length(); ++i)
            {
                const Communication::Voiture &v = listeVoitures[i];

                pstmt->setString(1, v.marque.in());
                pstmt->setString(2, v.modele.in());
                pstmt->setInt(3, v.annee);
                pstmt->setString(4, v.couleur.in());
                pstmt->setDouble(5, v.prix);

                pstmt->executeUpdate();
                std::cout << "[DB] Insertion de : " << v.marque.in() << " " << v.modele.in() << " réussie." << std::endl;
            }
        }
        catch (sql::SQLException &e)
        {
            std::cerr << "[Erreur MySQL] " << e.what()
                      << " (Code : " << e.getErrorCode() << ")" << std::endl;
        }
    }

    std::vector<std::map<std::string, std::string>> getAllByNameTable(const std::string &nomTable)
    {
        std::unique_ptr<sql::Connection> connexion = Connection::connecterMySQL();
        std::vector<std::map<std::string, std::string>> lignes;

        if (!connexion)
            return lignes;

        try
        {
            std::unique_ptr<sql::Statement> stmt(connexion->createStatement());
            std::unique_ptr<sql::ResultSet> resultat(stmt->executeQuery("SELECT * FROM " + nomTable));

            sql::ResultSetMetaData *metadata = resultat->getMetaData();
            int nombreColonnes = metadata->getColumnCount();

            while (resultat->next())
            {
                std::map<std::string, std::string> ligne;
                for (int i = 1; i <= nombreColonnes; i++)
                {
                    std::string nomColonne = metadata->getColumnName(i);
                    std::string valeur = resultat->getString(i);
                    ligne[nomColonne] = valeur;
                }
                lignes.push_back(ligne);
            }
        }
        catch (sql::SQLException &e)
        {
            std::cerr << "[Erreur MySQL] " << e.what()
                      << " (Code : " << e.getErrorCode() << ")" << std::endl;
        }

        return lignes;
    }

    double chercherNote(const Communication::ListeNotes &notes, const std::string &nom)
    {
        for (CORBA::ULong i = 0; i < notes.length(); ++i)
        {
            if (std::string(notes[i].identifiant.in()) == nom)
            {
                return notes[i].valeurNote;
            }
        }
        return -1.0;
    }

    template <typename T, typename Convertisseur>
    std::vector<T> convertirListe(
        const std::vector<std::map<std::string, std::string>> &lignes,
        Convertisseur convertir)
    {
        std::vector<T> resultat;
        for (const auto &ligne : lignes)
        {
            resultat.push_back(convertir(ligne));
        }
        return resultat;
    }

    std::vector<NoteEtudiantLocal> construireListe(const Communication::ListeNotes &notes)
    {
        std::vector<NoteEtudiantLocal> resultat;
        auto lignes = getAllByNameTable("etudiant");

        std::vector<EtudiantLocal> etudiants =
            convertirListe<EtudiantLocal>(
                lignes,
                [](const auto &ligne)
                {
                    EtudiantLocal etudiant;
                    etudiant.id = std::stoi(ligne.at("id"));
                    etudiant.nom = ligne.at("nom");
                    etudiant.prenom = ligne.at("prenom");
                    etudiant.identifiant = ligne.at("identifiant");
                    return etudiant;
                });

        for (const auto &etudiant : etudiants)
        {
            double note = chercherNote(notes, etudiant.nom);
            if (note != -1.0)
            {
                resultat.push_back({etudiant, note});
            }
        }

        return resultat;
    }

    // Implémentation conforme de l'interface IDL CppService
    void afficherInformations(const Communication::ListeNotes &liste, const char *ordre) override
    {
        std::string modeOrdre(ordre ? ordre : "");
        std::vector<NoteEtudiantLocal> listeTrie = construireListe(liste);

        if (modeOrdre == "ASC")
        {
            std::sort(
                listeTrie.begin(),
                listeTrie.end(),
                [](const NoteEtudiantLocal &a, const NoteEtudiantLocal &b)
                {
                    return a.note < b.note;
                });
        }
        else if (modeOrdre == "DESC")
        {
            std::sort(
                listeTrie.begin(),
                listeTrie.end(),
                [](const NoteEtudiantLocal &a, const NoteEtudiantLocal &b)
                {
                    return a.note > b.note;
                });
        }

        std::cout << "--- Affichage des notes (Ordre : " << (modeOrdre.empty() ? "N/A" : modeOrdre) << ") ---" << std::endl;
        for (const auto &item : listeTrie)
        {
            std::cout << "ID : " << item.etudiant.identifiant
                      << " | Nom : " << item.etudiant.nom
                      << " | Prénom : " << item.etudiant.prenom
                      << " | Note : " << item.note << std::endl;
        }
    }

    Communication::ListeInformations *InformationsEtudiantNote(
        const Communication::ListeNotes &liste,
        const char *ordre) override
    {
        std::string modeOrdre(ordre ? ordre : "");

        std::vector<NoteEtudiantLocal> listeTrie =
            construireListe(liste);

        if (modeOrdre == "ASC")
        {
            std::sort(
                listeTrie.begin(),
                listeTrie.end(),
                [](const NoteEtudiantLocal &a,
                   const NoteEtudiantLocal &b)
                {
                    return a.note < b.note;
                });
        }
        else if (modeOrdre == "DESC")
        {
            std::sort(
                listeTrie.begin(),
                listeTrie.end(),
                [](const NoteEtudiantLocal &a,
                   const NoteEtudiantLocal &b)
                {
                    return a.note > b.note;
                });
        }

        auto *resultat = new Communication::ListeInformations();

        resultat->length(listeTrie.size());

        for (std::size_t i = 0; i < listeTrie.size(); i++)
        {
            (*resultat)[i].identifiant =
                CORBA::string_dup(
                    listeTrie[i].etudiant.identifiant.c_str());

            (*resultat)[i].nom =
                CORBA::string_dup(
                    listeTrie[i].etudiant.nom.c_str());

            (*resultat)[i].prenom =
                CORBA::string_dup(
                    listeTrie[i].etudiant.prenom.c_str());

            (*resultat)[i].note =
                listeTrie[i].note;

            (*resultat)[i].rang =
                static_cast<CORBA::Long>(i + 1);
        }

        return resultat;
    }

    std::vector<std::string> chercherCours(
        const Communication::ListeInscriptions &inscriptions,
        const std::string &identifiant)
    {
        std::vector<std::string> cours;

        for (CORBA::ULong i = 0;
             i < inscriptions.length();
             i++)
        {
            if (identifiant ==
                std::string(inscriptions[i].identifiant.in()))
            {
                cours.push_back(
                    inscriptions[i].cours.in());
            }
        }

        return cours;
    }

    std::vector<InformationEtudiantMatieresLocal> construireListeCours(
        const Communication::ListeInscriptions &inscriptions)
    {
        std::vector<InformationEtudiantMatieresLocal> resultat;

        auto lignes = getAllByNameTable("etudiant");

        for (const auto &ligne : lignes)
        {
            InformationEtudiantMatieresLocal information;

            information.etudiant.id =
                std::stoi(ligne.at("id"));

            information.etudiant.nom =
                ligne.at("nom");

            information.etudiant.prenom =
                ligne.at("prenom");

            information.etudiant.identifiant =
                ligne.at("identifiant");

            information.cours =
                chercherCours(
                    inscriptions,
                    information.etudiant.identifiant);

            resultat.push_back(information);
        }

        return resultat;
    }

    Communication::ListeInformationsMatieres *
    recupererInformations(
        const Communication::ListeInscriptions &inscriptions) override
    {
        std::vector<InformationEtudiantMatieresLocal> resultat =
            construireListeCours(inscriptions);

        Communication::ListeInformationsMatieres *
            resultatCorba =
                new Communication::ListeInformationsMatieres();

        resultatCorba->length(resultat.size());

        for (CORBA::ULong i = 0;
             i < resultat.size();
             i++)
        {

            (*resultatCorba)[i].infoEtudiant.id =
                resultat[i].etudiant.id;

            (*resultatCorba)[i].infoEtudiant.nom =
                CORBA::string_dup(
                    resultat[i].etudiant.nom.c_str());

            (*resultatCorba)[i].infoEtudiant.prenom =
                CORBA::string_dup(
                    resultat[i].etudiant.prenom.c_str());

            (*resultatCorba)[i].infoEtudiant.identifiant =
                CORBA::string_dup(
                    resultat[i].etudiant.identifiant.c_str());


            (*resultatCorba)[i].cours.length(
                resultat[i].cours.size());

            for (CORBA::ULong j = 0;
                 j < resultat[i].cours.size();
                 j++)
            {
                (*resultatCorba)[i].cours[j] =
                    CORBA::string_dup(
                        resultat[i].cours[j].c_str());
            }
        }

        return resultatCorba;
    }
};