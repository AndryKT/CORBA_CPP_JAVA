#ifndef CONNECTION_HH
#define CONNECTION_HH

#include <memory>
#include <cppconn/connection.h>

#include "Communication.hh"

class Connection
{
public:

    static std::unique_ptr<sql::Connection> connecterMySQL();

    static Communication::ListeVoitures
    recupererListeVoitures();
};

#endif