#include "Connection.hh"

#include <iostream>

#include <mysql_driver.h>
#include <mysql_connection.h>

#include <cppconn/statement.h>
#include <cppconn/resultset.h>
#include <cppconn/exception.h>


std::unique_ptr<sql::Connection>
Connection::connecterMySQL()
{
    try
    {
        sql::mysql::MySQL_Driver* driver =
            sql::mysql::get_mysql_driver_instance();

        std::unique_ptr<sql::Connection> connexion(
            driver->connect(
                "tcp://127.0.0.1:3306",
                "root",
                ""
            )
        );

        connexion->setSchema(
            "voiture_ORBA_cpp"
        );

        std::cout
            << "Connexion à MySQL réussie."
            << std::endl;

        return connexion;
    }
    catch (sql::SQLException& e)
    {
        std::cerr
            << "[Erreur MySQL] "
            << e.what()
            << " (Code : "
            << e.getErrorCode()
            << ")"
            << std::endl;

        return nullptr;
    }
}


Communication::ListeVoitures
Connection::recupererListeVoitures()
{
    Communication::ListeVoitures listeVoitures;

    std::unique_ptr<sql::Connection> con =
        connecterMySQL();

    if (!con)
    {
        std::cerr
            << "[Erreur DB] Connexion impossible."
            << std::endl;

        return listeVoitures;
    }

    try
    {
        std::unique_ptr<sql::Statement> stmt(
            con->createStatement()
        );

        std::unique_ptr<sql::ResultSet> resultat(
            stmt->executeQuery(
                "SELECT id, marque, modele, annee, couleur, prix "
                "FROM voiture"
            )
        );

        while (resultat->next())
        {
            Communication::Voiture voiture;

            voiture.id =
                resultat->getInt("id");

            voiture.marque =
                CORBA::string_dup(
                    resultat
                        ->getString("marque")
                        .c_str()
                );

            voiture.modele =
                CORBA::string_dup(
                    resultat
                        ->getString("modele")
                        .c_str()
                );

            voiture.annee =
                resultat->getInt("annee");

            voiture.couleur =
                CORBA::string_dup(
                    resultat
                        ->getString("couleur")
                        .c_str()
                );

            voiture.prix =
                resultat->getDouble("prix");

            listeVoitures.length(
                listeVoitures.length() + 1
            );

            listeVoitures[
                listeVoitures.length() - 1
            ] = voiture;
        }
    }
    catch (sql::SQLException& e)
    {
        std::cerr
            << "[Erreur MySQL] "
            << e.what()
            << " (Code : "
            << e.getErrorCode()
            << ")"
            << std::endl;
    }

    return listeVoitures;
}