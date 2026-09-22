package server;

import Communication.JavaService;
import Communication.JavaServiceHelper;

import org.omg.CORBA.ORB;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

import server.service.JavaServiceImpl;

public class ServerJava {

    public static void main(String[] args) {

        try {

            // 1. Initialisation de l'ORB
            ORB orb = initialiserORB(args);

            // 2. Récupération et activation du RootPOA
            POA rootPOA = initialiserPOA(orb);

            // 3. Création du service CORBA
            JavaService javaService = creerService(rootPOA);

            // 4. Enregistrement dans le Naming Service
            enregistrerService(orb, javaService);

            // 5. Affichage de l'IOR
            afficherIOR(orb, javaService);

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


    // ==========================================
    // Initialisation de l'ORB
    // ==========================================

    public static ORB initialiserORB(String[] args) {

        return ORB.init(args, null);
    }


    // ==========================================
    // Initialisation du POA
    // ==========================================

    public static POA initialiserPOA(ORB orb) throws Exception {

        org.omg.CORBA.Object obj =
                orb.resolve_initial_references("RootPOA");

        POA rootPOA = POAHelper.narrow(obj);

        rootPOA.the_POAManager().activate();

        return rootPOA;
    }


    // ==========================================
    // Création du service CORBA
    // ==========================================

    public static JavaService creerService(POA rootPOA)
            throws Exception {

        // Création de notre service Java
        JavaServiceImpl serviceImpl =
                new JavaServiceImpl();

        // Transformation du service Java
        // en objet CORBA
        org.omg.CORBA.Object serviceRef =
                rootPOA.servant_to_reference(serviceImpl);

        // Transformation en JavaService
        JavaService javaService =
                JavaServiceHelper.narrow(serviceRef);

        return javaService;
    }


    // ==========================================
    // Enregistrement dans le Naming Service
    // ==========================================

    public static void enregistrerService(
            ORB orb,
            JavaService javaService)
            throws Exception {

        org.omg.CORBA.Object obj =
                orb.resolve_initial_references("NameService");

        NamingContextExt namingContext =
                NamingContextExtHelper.narrow(obj);

        namingContext.rebind(
                namingContext.to_name("JavaService"),
                javaService
        );

        System.out.println(
                "JavaService enregistré dans le Naming Service."
        );
    }


    // ==========================================
    // Affichage de l'IOR
    // ==========================================

    public static void afficherIOR(
            ORB orb,
            JavaService javaService) {

        String ior =
                orb.object_to_string(javaService);

        System.out.println("======================================");
        System.out.println("Serveur Java CORBA démarré");
        System.out.println("IOR :");
        System.out.println(ior);
        System.out.println("======================================");
    }
}