#include <iostream>
#include <memory>

#include <cppconn/statement.h>
#include <cppconn/resultset.h>
#include <cppconn/exception.h>

#include "CorbaUtilsClients.hh"
#include "../db/Connection.hh"
// #include "../server/service/CppServiceImpl.cpp"


void appelerJavaService(
    Communication::JavaService_ptr javaService,
    const Communication::ListeVoitures& listeVoitures
)
{
    javaService->ecrireVoitureDansFichier(listeVoitures);
}



Communication::ListeVoitures*
getAllVoituresFromJavaService(
    Communication::JavaService_ptr javaService
)
{
    return javaService->lireVoituresDepuisFichier();
}



int main(int argc, char* argv[])
{
    try
    {
        // 1. Initialisation de l'ORB
        CORBA::ORB_var orb =
            CorbaUtilsClients::initialiserORB(argc, argv);

        // 2. Récupération du Naming Service
        CosNaming::NamingContext_var namingContext =
            CorbaUtilsClients::recupererNamingService(orb);

        // 3. Recherche du service Java
        Communication::JavaService_var javaService =
            CorbaUtilsClients::chercherJavaService(namingContext);

        if (!CORBA::is_nil(javaService))
        {
            std::cout
                << "JavaService trouvé avec succès."
                << std::endl;

            // 4. Récupération des voitures depuis MySQL
            Communication::ListeVoitures listeVoitures =
                Connection::recupererListeVoitures();

            std::cout
                << "Nombre de voitures récupérées : "
                << listeVoitures.length()
                << std::endl;

            // 5. Envoi des voitures au serveur Java
            appelerJavaService(
                javaService,
                listeVoitures
            );
        }

        // 6. Destruction de l'ORB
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