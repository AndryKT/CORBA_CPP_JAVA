package server.model;

import Communication.Voiture;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class VoitureModel{
    public static void ecrireVoitureDansFichier(Object objet) throws IOException { 
        String chemin = "../db/voiture.txt";
        Field[] champs = objet.getClass().getDeclaredFields();
        StringBuilder contenu = new StringBuilder();

        for (int i = 0; i < champs.length; i++) {
            champs[i].setAccessible(true);
            try {
                contenu.append(champs[i].get(objet));
                if (i < champs.length - 1) {
                    contenu.append(";");
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        Files.writeString(Path.of(chemin), contenu.toString());
    }

    public static List<Object> getAllListeVoituresFromFile() throws IOException {
        String chemin = "../db/voiture.txt";
        String contenu = Files.readString(Path.of(chemin));
        String[] lignes = contenu.split("\n");
        List<Object> voitures = new ArrayList<>();

        for (String ligne : lignes) {
            String[] valeurs = ligne.split(";");
            if (valeurs.length == 4) {
                Voiture voiture = new Voiture();
                voiture.marque = valeurs[0];
                voiture.modele = valeurs[1];
                voiture.annee = Integer.parseInt(valeurs[2]);
                voiture.prix = Double.parseDouble(valeurs[3]);
                voitures.add(voiture);
            }
        }

        return voitures;
    }

    
}