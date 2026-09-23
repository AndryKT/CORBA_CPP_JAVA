package server.service;

import Communication.JavaServicePOA;
import Communication.CppService;
import Communication.Voiture;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;

public class JavaServiceImpl extends JavaServicePOA {

    private CppService cppService;

    @Override
    public String messageFromCpp(String message) {

        System.out.println(
                "Message reçu du C++ : " + message
        );

        return "Réponse envoyée par Java";
    }

    @Override
    public void setCppService(CppService service) {
        this.cppService = service;
        System.out.println( "Référence du service C++ reçue.");
    }

    // @Override
    // public void ecrireObjet(Object objet) throws IOException {
    //     String chemin = "../db/voiture.txt";
    //     Field[] champs = objet.getClass().getDeclaredFields();
    //     StringBuilder contenu = new StringBuilder();

    //     for (int i = 0; i < champs.length; i++) {
    //         champs[i].setAccessible(true);
    //         try {
    //             contenu.append(champs[i].get(objet));
    //             if (i < champs.length - 1) {
    //                 contenu.append(";");
    //             }
    //         } catch (IllegalAccessException e) {
    //             e.printStackTrace();
    //         }
    //     }
    //     Files.writeString(Path.of(chemin), contenu.toString());
    // }

    // @Override
    // public void ecrireObjet(String objet) {

    //     String chemin = "/home/andry/Documents/S5/MrTahina/ArchitectureLogicielle/CORBA/GITHUB/CORBA_CPP_JAVA/java/server/db/voiture.txt";

    //     try {
    //         Files.writeString(
    //             Path.of(chemin),
    //             objet
    //         );

    //         System.out.println("Voiture enregistrée.");

    //     } catch (IOException e) {
    //         System.err.println(
    //             "Erreur lors de l'écriture : " + e.getMessage()
    //         );
    //     }
    // }

    @Override
    public void ecrireVoitureDansFichier(Voiture[] listeVoitures) {

        String chemin = "/home/andry/Documents/S5/MrTahina/ArchitectureLogicielle/CORBA/GITHUB/CORBA_CPP_JAVA/java/server/db/voiture.txt";

        try{
            StringBuilder contenu = new StringBuilder();

            for (int i = 0; i < listeVoitures.length; i++) {
                Voiture voiture = listeVoitures[i];
                contenu.append(voiture.marque).append(";")
                        .append(voiture.modele).append(";")
                        .append(voiture.annee).append(";")
                        .append(voiture.couleur).append(";")
                        .append(voiture.prix);
                if (i < listeVoitures.length - 1) {
                    contenu.append("\n");
                }
            }

            Files.writeString(
                Path.of(chemin),
                contenu.toString()
            );

            System.out.println("Liste de voitures enregistrée.");

        } catch (IOException e) {
            System.err.println(
                "Erreur lors de l'écriture : " + e.getMessage()
            );
        }
    }
}
