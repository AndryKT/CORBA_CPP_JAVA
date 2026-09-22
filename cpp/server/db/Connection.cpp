#include <mysql_driver.h>
#include <mysql_connection.h>
#include <iostream>

sql::Connection* connecterMySQL()
{
    sql::mysql::MySQL_Driver* driver =
        sql::mysql::get_mysql_driver_instance();

    sql::Connection* connexion =
        driver->connect(
            "tcp://127.0.0.1:3306",
            "root",
            "mot_de_passe"
        );

    connexion->setSchema("ma_base");

    std::cout << "Connexion à MySQL réussie." << std::endl;

    return connexion;
}