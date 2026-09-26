package server.model;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;

public class Model {
    public static Object getAllContenuFile(String chemin) {
        try {
            String contenu = java.nio.file.Files.readString(java.nio.file.Path.of(chemin));
            return contenu;
        } catch (java.io.IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void ecrtitureDynamiquementDansFichier(Object objet, String nameFile) throws IOException { 
        String chemin = "../db/" + nameFile + ".txt";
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
}