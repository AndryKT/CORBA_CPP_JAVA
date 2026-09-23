package client;

import Communication.CppService;
import Communication.CppServiceHelper;
import Communication.Voiture;
// import Communication.ListeVoitures;

import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

import corba.CorbaInit;

public class Client {

    public static void main(String[] args) {

        CorbaInit corbaInit = new CorbaInit();

        try {

            // Initialisation de l'ORB
            ORB orb = corbaInit.initialiserORB(args);

            // Récupération du Naming Service
            org.omg.CORBA.Object obj = corbaInit.recupererNamingService(orb);

            NamingContextExt namingContext = NamingContextExtHelper.narrow(obj);

            // Recherche du CppService
            CppService cppService = corbaInit.chercherCppService(namingContext);

            System.out.println(
                    "CppService trouvé."
            );

            // Appel de la fonction C++
            // String response = cppService.messageFromJava("Bonjour C++, message envoyé depuis Java !");
            Voiture voiture1
                    = new Voiture(
                            0,
                            "Toyota",
                            "Corolla",
                            2022,
                            "Noir",
                            85000000.0
                    );

            Voiture voiture2
                    = new Voiture(
                            0,
                            "BMW",
                            "Serie 3",
                            2023,
                            "Blanc",
                            150000000.0
                    );

            Voiture voiture3
                    = new Voiture(
                            0,
                            "Peugeot",
                            "208",
                            2021,
                            "Rouge",
                            70000000.0
                    );

            // ==========================================
            // 5. Création de la liste CORBA
            // ==========================================
            Voiture[] listeVoitures
                    = new Voiture[3];

            listeVoitures[0] = voiture1;
            listeVoitures[1] = voiture2;
            listeVoitures[2] = voiture3;

            cppService.insererListeVoiture(listeVoitures);

            // System.out.println("Réponse du C++ : " + response);

            orb.destroy();

        } catch (Exception e) {

            System.err.println(
                    "Erreur du client Java :"
            );

            e.printStackTrace();
        }
    }
}
