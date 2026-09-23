package corba;

import Communication.JavaService;
import Communication.JavaServiceHelper;

import org.omg.CORBA.ORB;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContext;
import org.omg.CosNaming.NamingContextHelper;

import Communication.CppService;
import Communication.CppServiceHelper;

public class CorbaInit {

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

    public static NamingContext recupererNamingService(ORB orb) {

        try {

            org.omg.CORBA.Object namingObj
                    = orb.resolve_initial_references("NameService");

            if (namingObj == null) {

                System.err.println(
                        "Impossible de résoudre NameService"
                );

                return null;
            }

            NamingContext namingContext
                    = NamingContextHelper.narrow(namingObj);

            return namingContext;

        } catch (Exception e) {

            System.err.println(
                    "Erreur lors de la récupération du Naming Service :"
            );

            e.printStackTrace();

            return null;
        }
    }

    public static CppService chercherCppService(NamingContext namingContext) {

        try {

            NameComponent[] name= new NameComponent[1];

            name[0]
                    = new NameComponent("CppService","");

            org.omg.CORBA.Object serviceObj = namingContext.resolve(name);

            if (serviceObj == null) {

                System.err.println(
                        "Service CppService non trouvé dans le NameService"
                );

                return null;
            }

            CppService cppService = CppServiceHelper.narrow(serviceObj);

            return cppService;

        } catch (Exception e) {

            System.err.println(
                    "Erreur lors de la recherche de CppService :"
            );

            e.printStackTrace();

            return null;
        }
    }
}
