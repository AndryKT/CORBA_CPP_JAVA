#include <iostream>
#include "CorbaUtilsClients.hh"

void appelerJavaService(Communication::JavaService_ptr javaService)
{
    // CORBA::String_var response = javaService->messageFromCpp("Bonjour Java ! Message envoyé depuis C++.");
    javaService->ecrireObjet("Toyota;Corolla;2022;Noire;85000000");

    // std::cout << "Réponse de Java : " << response << std::endl;
}
    
int main(int argc, char* argv[])
{
    try
    {
        // 1. Initialisation de l'ORB via utilitaire
        CORBA::ORB_var orb = CorbaUtilsClients::initialiserORB(argc, argv);

        // 2. Récupération du Naming Service
        CosNaming::NamingContext_var namingContext = CorbaUtilsClients::recupererNamingService(orb);

        // 3. Recherche du service Java
        Communication::JavaService_var javaService = CorbaUtilsClients::chercherJavaService(namingContext);

        if (!CORBA::is_nil(javaService)) {
            std::cout << "JavaService trouvé avec succès." << std::endl;
            
            // 4. Appel de la méthode
            appelerJavaService(javaService);
        }

        // 5. Destruction de l'ORB
        orb->destroy();

        return 0;
    }
    catch (const CORBA::Exception& e)
    {
        std::cerr << "Erreur CORBA : " << e._name() << std::endl;
        return 1;
    }
    catch (...)
    {
        std::cerr << "Erreur inconnue." << std::endl;
        return 1;
    }
}