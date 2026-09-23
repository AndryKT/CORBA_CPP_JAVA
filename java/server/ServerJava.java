package server;

import Communication.JavaService;
import Communication.JavaServiceHelper;

import org.omg.CORBA.ORB;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

import server.service.*;
import corba.CorbaInit;


public class ServerJava {

    public static void main(String[] args) {
        CorbaInit corbaInit = new CorbaInit();
        CorbaService corbaService = new CorbaService();

        try {

            // 1. Initialisation de l'ORB
            ORB orb = corbaInit.initialiserORB(args);

            // 2. Récupération et activation du RootPOA
            POA rootPOA = corbaInit.initialiserPOA(orb);

            // 3. Création du service CORBA
            JavaService javaService = corbaService.creerService(rootPOA);

            // 4. Enregistrement dans le Naming Service
            corbaService.enregistrerService(orb, javaService);

            // 5. Affichage de l'IOR
            corbaService.afficherIOR(orb, javaService);

            // 6. Attente des appels CORBA
            System.out.println("En attente des appels CORBA...");

            orb.run();

        } catch (Exception e) {

            System.err.println(
                "Erreur du serveur Java : " + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}