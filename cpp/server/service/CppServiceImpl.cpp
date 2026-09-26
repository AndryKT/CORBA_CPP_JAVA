#include <iostream>

#include "Communication.hh"
#include "../../db/Connection.hh"
#include <cppconn/prepared_statement.h>

#include <memory>
#include <vector>
#include <map>
#include <string>

#include <cppconn/connection.h>
#include <cppconn/statement.h>
#include <cppconn/resultset.h>
#include <cppconn/metadata.h>
#include <cppconn/exception.h>

class CppServiceImpl : public POA_Communication::CppService
{
public:
    char *messageFromJava(const char *message) override
    {
        std::cout
            << "Message reçu de Java : "
            << message
            << std::endl;

        const char *response =
            "Bonjour Java, réponse envoyée depuis C++ !";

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
            // Préparation de la requête INSERT (l'ID est Omis car AUTO_INCREMENT)
            std::unique_ptr<sql::PreparedStatement> pstmt(
                con->prepareStatement(
                    "INSERT INTO voiture (marque, modele, annee, couleur, prix) VALUES (?, ?, ?, ?, ?)"));

            // Parcours de la séquence CORBA
            for (CORBA::ULong i = 0; i < listeVoitures.length(); ++i)
            {
                // Extraction des données de la structure Voiture
                const Communication::Voiture &v = listeVoitures[i];

                // Association des paramètres (indexation JDBC commence à 1)
                pstmt->setString(1, v.marque.in());
                pstmt->setString(2, v.modele.in());
                pstmt->setInt(3, v.annee);
                pstmt->setString(4, v.couleur.in());
                pstmt->setDouble(5, v.prix);

                // Exécution de la requête d'insertion
                pstmt->executeUpdate();

                std::cout << "[DB] Insertion de : " << v.marque.in() << " " << v.modele.in() << " réussie." << std::endl;
            }

            return;
        }
        catch (sql::SQLException &e)
        {
            std::cerr << "[Erreur MySQL] " << e.what()
                      << " (Code : " << e.getErrorCode() << ")" << std::endl;
            return;
        }
    }

    std::vector<std::map<std::string, std::string>> getAllByNameTable(const std::string &nomTable)
    {
        std::unique_ptr<sql::Connection> connexion = Connection::connecterMySQL();
        std::vector<std::map<std::string, std::string>> lignes;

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
            std::cerr
                << "[Erreur MySQL] "
                << e.what()
                << " (Code : "
                << e.getErrorCode()
                << ")"
                << std::endl;
        }

        return lignes;
    }

    double chercherNote(const std::vector<NoteEtudiant> &notes, const std::string &identifiant)
    {
        for (const auto &note : notes)
        {
            if (note.identifiant == identifiant)
            {
                return note.note;
            }
        }

        return -1;
    }

    std::vector<NoteEtudiant> construireListe(const std::vector<Etudiant> &etudiants, const std::vector<Note> &notes)
    {
        std::vector<NoteEtudiant> resultat;

        for (const auto &etudiant : etudiants)
        {
            double note = chercherNote(
                notes,
                etudiant.identifiant);

            if (note != -1)
            {
                resultat.push_back({etudiant, note});
            }
        }

        return resultat;
    }

    void trierParNote(std::vector<NoteEtudiant> &liste, const std::string &ordre){
        if (ordre == "ASC")
        {
            std::sort(
                liste.begin(),
                liste.end(),
                [](const NoteEtudiant &a,
                   const NoteEtudiant &b)
                {
                    return a.note < b.note;
                });
        }
        else if (ordre == "DESC")
        {
            std::sort(
                liste.begin(),
                liste.end(),
                [](const NoteEtudiant &a,
                   const NoteEtudiant &b)
                {
                    return a.note > b.note;
                });
        }
    }
};