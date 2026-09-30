package client.ui;

import Communication.InformationEtudiant;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class MainFrame {
    public MainFrame(InformationEtudiant[] informations) {
        String[] colonnes = {"Nom", "Prénom", "Identifiant", "Note"};
        Object[][] lignes = new Object[informations.length][colonnes.length];

        for (int i = 0; i < informations.length; i++) {
            InformationEtudiant information = informations[i];
            lignes[i][0] = information.nom;
            lignes[i][1] = information.prenom;
            lignes[i][2] = information.identifiant;
            lignes[i][3] = information.note;
        }

        DefaultTableModel modele = new DefaultTableModel(lignes, colonnes) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(modele);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFillsViewportHeight(true);

        JFrame frame = new JFrame("Gestion des notes");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new JScrollPane(table));
        frame.getRootPane().setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        frame.setSize(700, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}