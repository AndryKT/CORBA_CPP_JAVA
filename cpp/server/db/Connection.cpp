#include <mysql_driver.h>
#include <mysql_connection.h>
#include <cppconn/exception.h>
#include <iostream>
#include <memory>

std::unique_ptr<sql::Connection> connecterMySQL()
{
    try 
    {
        sql::mysql::MySQL_Driver* driver = sql::mysql::get_mysql_driver_instance();

        std::unique_ptr<sql::Connection> connexion(
            driver->connect("tcp://127.0.0.1:3306", "root", "")
        );

        connexion->setSchema("voiture_ORBA_cpp");

        std::cout << "Connexion à MySQL réussie." << std::endl;

        return connexion;
    }
    catch (sql::SQLException& e) 
    {
        std::cerr << "[Erreur MySQL] " << e.what() 
                  << " (Code d'erreur : " << e.getErrorCode() << ")" << std::endl;
        return nullptr;
    }
}