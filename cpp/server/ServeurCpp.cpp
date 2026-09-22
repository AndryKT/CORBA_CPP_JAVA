#include <iostream>
#include <fstream>

#include <omniORB4/CORBA.h>
#include <omniORB4/Naming.hh>

#include "Communication.hh"
#include "service/CppServiceImpl.cpp"


int main(int argc, char* argv[])
{
    try
    {
        // Initialisation de l'ORB
        CORBA::ORB_var orb =
            CORBA::ORB_init(argc, argv);

        // Récupération du RootPOA
        CORBA::Object_var obj =
            orb->resolve_initial_references("RootPOA");

        PortableServer::POA_var rootPOA =
            PortableServer::POA::_narrow(obj);

        // Activation du POA Manager
        PortableServer::POAManager_var poaManager =
            rootPOA->the_POAManager();

        poaManager->activate();

        // Création du service C++
        CppServiceImpl* serviceImpl =
            new CppServiceImpl();

        // Activation du servant
        PortableServer::ObjectId_var oid =
            rootPOA->activate_object(serviceImpl);

        // Obtention de la référence CORBA
        CORBA::Object_var serviceObj =
            rootPOA->id_to_reference(oid);

        Communication::CppService_var cppService =
            Communication::CppService::_narrow(serviceObj);

        // Connexion au Naming Service
        CORBA::Object_var namingObj =
            orb->resolve_initial_references("NameService");

        CosNaming::NamingContext_var namingContext =
            CosNaming::NamingContext::_narrow(namingObj);

        // Nom du service
        CosNaming::Name name;
        name.length(1);

        name[0].id =
            CORBA::string_dup("CppService");

        name[0].kind =
            CORBA::string_dup("");

        // Enregistrement dans omniNames
        namingContext->rebind(
            name,
            cppService
        );

        std::cout
            << "======================================"
            << std::endl;

        std::cout
            << "Serveur C++ CORBA démarré"
            << std::endl;

        std::cout
            << "CppService enregistré dans le Naming Service."
            << std::endl;

        std::cout
            << "======================================"
            << std::endl;

        // Attente des appels CORBA
        orb->run();

        // Nettoyage
        orb->destroy();

        delete serviceImpl;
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

    return 0;
}