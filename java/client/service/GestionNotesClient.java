package client.service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import Communication.Note;
import Communication.CppService;
import Communication.InformationEtudiant;
import Communication.Inscription;
import Communication.InformationEtudiantMatieres;

public class GestionNotesClient {

    public static InformationEtudiant[] lireEtEnvoyerNotes(String cheminFichier, CppService cppService, String ordre) {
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
                    String nom = parties[0].trim();
                    try {
                        double valeurNote = Double.parseDouble(parties[1].trim());

                        // Instanciation de la structure Note générée par IDL
                        Note note = new Note();
                        note.identifiant = nom;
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
            return new InformationEtudiant[0];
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
            return informations;

        } else {
            System.err.println("[Erreur] Le service C++ n'est pas initialisé.");
            return new InformationEtudiant[0];
        }
    }

    public static void lireEtEnvoyerCours(
            String cheminFichier,
            CppService cppService) {

        List<Inscription> listeInscriptionsTemp
                = new ArrayList<>();

        // 1. Lecture du fichier ligne par ligne
        try (BufferedReader br
                = new BufferedReader(
                        new FileReader(cheminFichier))) {

            String ligne;
            int numLigne = 0;

            while ((ligne = br.readLine()) != null) {

                numLigne++;
                ligne = ligne.trim();

                // Ignorer les lignes vides
                if (ligne.isEmpty()) {
                    continue;
                }

                // Découpage avec ;
                String[] parties = ligne.split(";");

                if (parties.length == 2) {

                    String identifiant
                            = parties[0].trim();

                    String cours
                            = parties[1].trim();

                    // Vérifier que les deux valeurs existent
                    if (identifiant.isEmpty()
                            || cours.isEmpty()) {

                        System.err.println(
                                "[Avertissement] Données vides à la ligne "
                                + numLigne
                                + " : "
                                + ligne
                        );

                        continue;
                    }

                    // Création de l'objet CORBA
                    Inscription inscription = new Inscription();

                    inscription.identifiant
                            = identifiant;

                    inscription.cours
                            = cours;

                    listeInscriptionsTemp.add(
                            inscription
                    );

                } else {

                    System.err.println(
                            "[Avertissement] Format incorrect à la ligne "
                            + numLigne
                            + " : "
                            + ligne
                    );
                }
            }

        } catch (IOException e) {

            System.err.println(
                    "[Erreur] Impossible de lire le fichier : "
                    + e.getMessage()
            );

            return;
        }

        // 2. Conversion en tableau CORBA
        Inscription[] tableauInscriptions
                = listeInscriptionsTemp.toArray(
                        new Inscription[0]
                );

        // 3. Envoi au serveur C++
        if (cppService != null) {

            System.out.println(
                    "Envoi de "
                    + tableauInscriptions.length
                    + " inscriptions au service C++..."
            );

            InformationEtudiantMatieres[] informations
                    = cppService.recupererInformations(
                            tableauInscriptions
                    );

            System.out.println(
                    "Réponse reçue du serveur C++."
            );

            // 4. Affichage du résultat
            for (InformationEtudiantMatieres info
                    : informations) {

                System.out.println(
                        "ID : "
                        + info.infoEtudiant.id
                );

                System.out.println(
                        "Nom : "
                        + info.infoEtudiant.nom
                );

                System.out.println(
                        "Prénom : "
                        + info.infoEtudiant.prenom
                );

                System.out.println(
                        "Identifiant : "
                        + info.infoEtudiant.identifiant
                );

                System.out.println("Cours :");

                if (info.cours != null) {

                    for (String cours : info.cours) {

                        System.out.println(
                                "  - " + cours
                        );
                    }
                }

                System.out.println("-----------------------------");
            }

        } else {

            System.err.println(
                    "[Erreur] Le service C++ n'est pas initialisé."
            );
        }
    }
}
