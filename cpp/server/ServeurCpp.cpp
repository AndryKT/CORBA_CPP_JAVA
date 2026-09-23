#include <iostream>

#include "Communication.hh"
#include "service/CppServiceImpl.cpp"
#include "CorbaUtilsServer.hh"

int main(int argc, char* argv[])
{
    CppServiceImpl* serviceImpl = nullptr;

    try
    {
        // 1. Initialisation de l'ORB
        CORBA::ORB_var orb = CORBA::ORB_init(argc, argv);

        // 2. Initialisation du POA et du Naming Service
        PortableServer::POA_var rootPOA = CorbaUtilsServer::initPOA(orb);
        CosNaming::NamingContext_var namingContext = CorbaUtilsServer::getNamingContext(orb);

        // 3. Instanciation et enregistrement du service
        serviceImpl = new CppServiceImpl();
        CorbaUtilsServer::registerService(rootPOA, namingContext, serviceImpl, "CppService");

        std::cout << "======================================\n"
                  << "Serveur C++ CORBA démarré\n"
                  << "CppService enregistré dans le Naming Service.\n"
                  << "======================================\n";

        // 4. Boucle d'écoute des requêtes
        orb->run();

        // 5. Nettoyage
        orb->destroy();
        delete serviceImpl;
        serviceImpl = nullptr;
    }
    catch (const CORBA::Exception& e)
    {
        std::cerr << "Erreur CORBA : " << e._name() << std::endl;
        delete serviceImpl;
        return 1;
    }
    catch (const std::exception& e)
    {
        std::cerr << "Erreur Système : " << e.what() << std::endl;
        delete serviceImpl;
        return 1;
    }
    catch (...)
    {
        std::cerr << "Erreur inconnue." << std::endl;
        delete serviceImpl;
        return 1;
    }

    return 0;
}