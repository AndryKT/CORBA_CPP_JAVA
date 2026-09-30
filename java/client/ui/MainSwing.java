package client.ui;

import Communication.InformationEtudiant;

public class MainSwing {
    public static void afficher(InformationEtudiant[] informations) {
        javax.swing.SwingUtilities.invokeLater(() -> new MainFrame(informations));
    }
}