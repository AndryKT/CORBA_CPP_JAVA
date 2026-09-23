#ifndef CONNECTION_HH
#define CONNECTION_HH

#include <memory>
#include <cppconn/connection.h>
#include <cppconn/prepared_statement.h>

std::unique_ptr<sql::Connection> connecterMySQL();

#endif