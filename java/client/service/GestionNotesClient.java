package client.service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import Communication.Note;
import Communication.CppService;
import Communication.InformationEtudiant;

public class GestionNotesClient {

    public static void lireEtEnvoyerNotes(String cheminFichier, CppService cppService, String ordre) {
        List<Note> listeNotesTemp = new ArrayList<>();

        // 1. Lecture du fichier ligne par ligne
        try (BufferedReader br = new BufferedReader(new FileReader(cheminFichier))) {
            String ligne;
            int numLigne = 0;

            while ((ligne = br.readLine()) != null) {
                numLigne++;
                ligne = ligne.trim();

                // Ignorer les lignes vides
                if (ligne.isEmpty()) {
                    continue;
                }

                // Découpage de la ligne sur le caractère ';'
                String[] parties = ligne.split(";");

                if (parties.length == 2) {
                    String identifiant = parties[0].trim();
                    try {
                        double valeurNote = Double.parseDouble(parties[1].trim());

                        // Instanciation de la structure Note générée par IDL
                        Note note = new Note();
                        note.identifiant = identifiant;
                        note.valeurNote = valeurNote;

                        listeNotesTemp.add(note);
                    } catch (NumberFormatException e) {
                        System.err.println("[Avertissement] Note invalide à la ligne " + numLigne + " : " + parties[1]);
                    }
                } else {
                    System.err.println("[Avertissement] Format incorrect à la ligne " + numLigne + " : " + ligne);
                }
            }
        } catch (IOException e) {
            System.err.println("[Erreur] Impossible de lire le fichier : " + e.getMessage());
            return;
        }

        // 2. Conversion de la liste Java en tableau C-Style / CORBA Sequence
        Note[] tableauNotes = listeNotesTemp.toArray(new Note[0]);

        // 3. Envoi au serveur C++
        if (cppService != null) {
            System.out.println("Envoi de " + tableauNotes.length + " notes au service C++...");
            cppService.afficherInformations(tableauNotes, ordre);
            System.out.println("Envoi terminé avec succès.");

            InformationEtudiant[] informations = cppService.InformationsEtudiantNote(tableauNotes, ordre);
            for (InformationEtudiant info : informations) {
                System.out.println(
                        "ID : " + info.identifiant
                        + " | Nom : " + info.nom
                        + " | Prénom : " + info.prenom
                        + " | Note : " + info.note
                );
            }

        } else {
            System.err.println("[Erreur] Le service C++ n'est pas initialisé.");
        }
    }
}
