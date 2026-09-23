#include <iostream>
#include "CorbaUtilsClients.hh"

void appelerJavaService(Communication::JavaService_ptr javaService, const Communication::ListeVoitures& listeVoitures)
{
    javaService->ecrireVoitureDansFichier(listeVoitures);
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

            Communication::Voiture voiture1;
            voiture1.id = 1;
            voiture1.marque = CORBA::string_dup("Toyota");
            voiture1.modele = CORBA::string_dup("Corolla");
            voiture1.annee = 2020;
            voiture1.couleur = CORBA::string_dup("Rouge");
            voiture1.prix = 20000.0;

            Communication::Voiture voiture2;
            voiture2.id = 2;
            voiture2.marque = CORBA::string_dup("Honda");  
            voiture2.modele = CORBA::string_dup("Civic");
            voiture2.annee = 2019;
            voiture2.couleur = CORBA::string_dup("Noir");
            voiture2.prix = 18000.0;

            Communication::ListeVoitures listeVoitures;
            listeVoitures.length(2);
                    
            listeVoitures[0] = voiture1;
            listeVoitures[1] = voiture2;
            
            // 4. Appel de la méthode
            appelerJavaService(javaService , listeVoitures);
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