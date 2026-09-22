#include <iostream>

#include <omniORB4/CORBA.h>
#include <omniORB4/Naming.hh>

#include "Communication.hh"

int main(int argc, char* argv[])
{
    try
    {
        // Initialisation de l'ORB
        CORBA::ORB_var orb =
            CORBA::ORB_init(argc, argv);

        // Récupération du Naming Service
        CORBA::Object_var namingObj =
            orb->resolve_initial_references("NameService");

        CosNaming::NamingContext_var namingContext =
            CosNaming::NamingContext::_narrow(namingObj);

        // Recherche de JavaService
        CosNaming::Name name;
        name.length(1);

        name[0].id =
            CORBA::string_dup("JavaService");

        name[0].kind =
            CORBA::string_dup("");

        CORBA::Object_var serviceObj =
            namingContext->resolve(name);

        // Conversion en JavaService
        Communication::JavaService_var javaService =
            Communication::JavaService::_narrow(serviceObj);

        std::cout
            << "JavaService trouvé."
            << std::endl;

        // Appel Java
        CORBA::String_var response =
            javaService->messageFromCpp(
                "Bonjour Java ! Message envoyé depuis C++."
            );

        std::cout
            << "Réponse de Java : "
            << response
            << std::endl;

        orb->destroy();

        return 0;
    }
    catch (const CORBA::Exception& e)
    {
        std::cerr
            << "Erreur CORBA : "
            << e._name()
            << std::endl;

        return 1;
    }
    catch (...)
    {
        std::cerr
            << "Erreur inconnue."
            << std::endl;

        return 1;
    }
}