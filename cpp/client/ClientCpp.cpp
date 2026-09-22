#include <iostream>

#include <omniORB4/CORBA.h>
#include <omniORB4/Naming.hh>

#include "Communication.hh"


// =====================================================
// Initialisation de l'ORB
// =====================================================

CORBA::ORB_var initialiserORB(int argc, char* argv[])
{
    return CORBA::ORB_init(argc, argv);
}


// =====================================================
// Récupération du Naming Service
// =====================================================

CosNaming::NamingContext_var recupererNamingService(
    CORBA::ORB_ptr orb)
{
    CORBA::Object_var namingObj =
        orb->resolve_initial_references("NameService");

    CosNaming::NamingContext_var namingContext =
        CosNaming::NamingContext::_narrow(namingObj);

    return namingContext;
}


// =====================================================
// Recherche de JavaService
// =====================================================

Communication::JavaService_var chercherJavaService(
    CosNaming::NamingContext_ptr namingContext)
{
    CosNaming::Name name;

    name.length(1);

    name[0].id =
        CORBA::string_dup("JavaService");

    name[0].kind =
        CORBA::string_dup("");

    CORBA::Object_var serviceObj =
        namingContext->resolve(name);

    Communication::JavaService_var javaService =
        Communication::JavaService::_narrow(serviceObj);

    return javaService;
}


// =====================================================
// Appel du service Java
// =====================================================

void appelerJavaService(
    Communication::JavaService_ptr javaService)
{
    CORBA::String_var response =
        javaService->messageFromCpp(
            "Bonjour Java ! Message envoyé depuis C++."
        );

    std::cout
        << "Réponse de Java : "
        << response
        << std::endl;
}


// =====================================================
// Programme principal
// =====================================================

int main(int argc, char* argv[])
{
    try
    {
        // 1. Initialisation de l'ORB
        CORBA::ORB_var orb =
            initialiserORB(argc, argv);


        // 2. Récupération du Naming Service
        CosNaming::NamingContext_var namingContext =
            recupererNamingService(orb);


        // 3. Recherche de JavaService
        Communication::JavaService_var javaService =
            chercherJavaService(namingContext);

        std::cout
            << "JavaService trouvé."
            << std::endl;


        // 4. Appel du service Java
        appelerJavaService(javaService);


        // 5. Arrêt de l'ORB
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