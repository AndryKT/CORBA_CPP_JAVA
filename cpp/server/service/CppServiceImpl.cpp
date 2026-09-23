#include <iostream>

#include "Communication.hh"
#include "../../db/Connection.hh"
#include <cppconn/prepared_statement.h>

class CppServiceImpl :
    public POA_Communication::CppService
{
public:

    char* messageFromJava(const char* message) override
    {
        std::cout
            << "Message reçu de Java : "
            << message
            << std::endl;

        const char* response =
            "Bonjour Java, réponse envoyée depuis C++ !";

        return CORBA::string_dup(response);
    }


    void insererListeVoiture(const Communication::ListeVoitures& listeVoitures) override
    {
        std::unique_ptr<sql::Connection> con = Connection::connecterMySQL();
        if (!con) {
            std::cerr << "[Erreur DB] Connexion à la base de données inexistante." << std::endl;
            return ;
        }
 
        if (listeVoitures.length() == 0) {
            std::cout << "[Info DB] La liste de voitures est vide, rien à insérer." << std::endl;
            return ;
        }
 
        try {
            // Préparation de la requête INSERT (l'ID est Omis car AUTO_INCREMENT)
            std::unique_ptr<sql::PreparedStatement> pstmt(
                con->prepareStatement(
                    "INSERT INTO voiture (marque, modele, annee, couleur, prix) VALUES (?, ?, ?, ?, ?)"
                )
            ); 

            // Parcours de la séquence CORBA
            for (CORBA::ULong i = 0; i < listeVoitures.length(); ++i) {
                // Extraction des données de la structure Voiture
                const Communication::Voiture& v = listeVoitures[i];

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

            return ;
        } 
        catch (sql::SQLException& e) {
            std::cerr << "[Erreur MySQL] " << e.what() 
                      << " (Code : " << e.getErrorCode() << ")" << std::endl;
            return;
        }
    }
};