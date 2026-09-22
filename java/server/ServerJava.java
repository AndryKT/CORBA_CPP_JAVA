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
            ORB orb = ORB.init(args, null);

            // 2. Récupération du RootPOA
            org.omg.CORBA.Object obj = orb.resolve_initial_references("RootPOA");

            POA rootPOA = POAHelper.narrow(obj);

            // 3. Activation du POA ressponsabble de l'ecoute des requêtes CORBA
            rootPOA.the_POAManager().activate();

            // 4. Création de notre service
            JavaServiceImpl serviceImpl = new JavaServiceImpl();

            // 5. Transformation du service Java
            //    en objet CORBA
            org.omg.CORBA.Object serviceRef
                    = rootPOA.servant_to_reference(serviceImpl);

            JavaService javaService = JavaServiceHelper.narrow(serviceRef);

            // 6. Récupération du Naming Context
            NamingContextExt namingContext = NamingContextExtHelper.narrow(orb.resolve_initial_references("NameService")
            );

            namingContext.rebind(namingContext.to_name("JavaService"), javaService
            );

            System.out.println("JavaService enregistré dans le Naming Service."
            );

            // 6. Affichage de la référence CORBA
            String ior = orb.object_to_string(javaService);

            System.out.println("======================================"
            );

            System.out.println("Serveur Java CORBA démarré");

            System.out.println("IOR :");

            System.out.println(ior);

            System.out.println("======================================"
            );

            System.out.println("En attente des appels CORBA...");

            // 7. L'ORB attend les appels distants
            orb.run();

        } catch (Exception e) {

            System.err.println("Erreur du serveur Java :" + e.getMessage());

            e.printStackTrace();
        }
    }
}
