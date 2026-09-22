#include <iostream>

#include "Communication.hh"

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
};