#include <mysql_driver.h>
#include <mysql_connection.h>
#include <iostream>

sql::Connection* connecterMySQL()
{
    sql::mysql::MySQL_Driver* driver = sql::mysql::get_mysql_driver_instance();

    sql::Connection* connexion =
        driver->connect(
            "localhost",
            "root",
            ""
        );

    connexion->setSchema("voiture_ORBA_cpp");

    std::cout << "Connexion à MySQL réussie." << std::endl;

    return connexion;
}