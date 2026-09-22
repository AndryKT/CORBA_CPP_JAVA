package server.service;

import Communication.JavaService;
import Communication.JavaServiceHelper;

import org.omg.CORBA.ORB;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

import server.service.JavaServiceImpl;

public class CorbaService {

    // Initialisation de l'ORB
    public static ORB initialiserORB(String[] args) {
        return ORB.init(args, null);
    }

    // Initialisation du POA
    public static POA initialiserPOA(ORB orb) throws Exception {

        // Récupération de la référence du RootPOA responsable de l'ecoute des requetes CORBA
        org.omg.CORBA.Object obj = orb.resolve_initial_references("RootPOA");
        POA rootPOA = POAHelper.narrow(obj);

        // Activation du POA Manager
        rootPOA.the_POAManager().activate();

        return rootPOA;
    }


    
    // Création du service CORBA
    public static JavaService creerService(POA rootPOA)
            throws Exception {

        // Création de notre service Java
        JavaServiceImpl serviceImpl = new JavaServiceImpl();

        // Transformation du service Java en objet CORBA
        org.omg.CORBA.Object serviceRef = rootPOA.servant_to_reference(serviceImpl);

        // Transformation en JavaService
        JavaService javaService = JavaServiceHelper.narrow(serviceRef);

        return javaService;
    }


    
    // Enregistrement dans le Naming Service
    public static void enregistrerService(ORB orb, JavaService javaService)throws Exception {
        // Récupération de la référence du Naming Service
        org.omg.CORBA.Object obj = orb.resolve_initial_references("NameService");
        
        // Transformation en NamingContextExt pour pouvoir utiliser les noms de service
        NamingContextExt namingContext = NamingContextExtHelper.narrow(obj);

        // Enregistrement du service JavaService dans le Naming Service
        namingContext.rebind(
                namingContext.to_name("JavaService"),
                javaService
        );

        System.out.println(
                "JavaService enregistré dans le Naming Service."
        );
    }


    
    // Affichage de l'IOR
    public static void afficherIOR(ORB orb, JavaService javaService) {
        String ior = orb.object_to_string(javaService);

        System.out.println("======================================");
        System.out.println("Serveur Java CORBA démarré");
        System.out.println("IOR :");
        System.out.println(ior);
        System.out.println("======================================");
    }
}