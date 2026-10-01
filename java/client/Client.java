package client;

import Communication.CppService;
import Communication.CppServiceHelper;
import Communication.Voiture;
import Communication.Inscription;
// import Communication.ListeVoitures;

import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

import corba.CorbaInit;
import client.service.GestionNotesClient;
import client.ui.MainSwing;
import Communication.InformationEtudiant;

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

        String cheminFichier = "/home/andry/Documents/S5/MrTahina/ArchitectureLogicielle/CORBA/GITHUB/CORBA_CPP_JAVA/java/db/bdd.txt";
        String ordreTri = "DESC"; // "ASC" pour ordre croissant, "DESC" pour ordre décroissant

        InformationEtudiant[] informations = GestionNotesClient.lireEtEnvoyerNotes(
            cheminFichier, cppService, ordreTri);

        MainSwing.afficher(informations);

        String cheminFichierMat = "/home/andry/Documents/S5/MrTahina/ArchitectureLogicielle/CORBA/GITHUB/CORBA_CPP_JAVA/java/db/matiere.txt";
        // GestionNotesClient.lireEtEnvoyerCours(cheminFichierMat, cppService);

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
