package client;

import Communication.CppService;
import Communication.CppServiceHelper;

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
            String response = cppService.messageFromJava("Bonjour C++, message envoyé depuis Java !");

            System.out.println("Réponse du C++ : " + response);

            orb.destroy();

        } catch (Exception e) {

            System.err.println(
                    "Erreur du client Java :"
            );

            e.printStackTrace();
        }
    }
}