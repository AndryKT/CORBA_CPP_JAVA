DROP DATABASE IF EXISTS voiture_ORBA_cpp;

CREATE DATABAE voiture_ORBA_cpp;

USE voiture_ORBA_cpp;

CREATE TABLE IF NOT EXISTS voiture (
    id INT AUTO_INCREMENT PRIMARY KEY,
    marque VARCHAR(50) NOT NULL,
    modele VARCHAR(50) NOT NULL,
    annee INT NOT NULL,
    couleur VARCHAR(20) NOT NULL,
    prix DECIMAL(10, 2) NOT NULL
);

INSERT INTO voiture (marque, modele, annee, couleur, prix) VALUES
('Peugeot', '208', 2021, 'Bleu', 15500.00),
('Renault', 'Clio V', 2022, 'Rouge', 16800.00),
('Volkswagen', 'Golf 8', 2020, 'Gris', 22400.00),
('Toyota', 'Yaris Hybrid', 2023, 'Blanc', 20500.00),
('BMW', 'Série 3', 2019, 'Noir', 28900.00),
('Citroën', 'C3', 2021, 'Gris', 13900.00),
('Audi', 'A3 Sportback', 2022, 'Noir', 31200.00),
('Ford', 'Fiesta', 2018, 'Bleu', 11500.00),
('Mercedes-Benz', 'Classe A', 2021, 'Argent', 29500.00),
('Tesla', 'Model 3', 2023, 'Blanc', 39990.00);

ALTER TABLE voiture
MODIFY prix DECIMAL(15,2) NOT NULL;


CREATE TABLE IF NOT EXISTS etudiant (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(50) NOT NULL,
    prenom VARCHAR(50) NOT NULL,
    identifiant VARCHAR(20) NOT NULL UNIQUE
);

INSERT INTO etudiant (nom, prenom, identifiant) VALUES
('Rakoto', 'Andry', 'ETU00001'),
('Rajaonarivelo', 'Lalao', 'ETU00002'),
('Rasoa', 'Hery', 'ETU00003'),
('Rakotomalala', 'Faly', 'ETU00004'),
('Rabe', 'Miora', 'ETU00005'),
('Rasolo', 'Tiana', 'ETU00016'),
('Rakotomamonjy', 'Haja', 'ETU00007'),
('Rasoanaivo', 'Mamy', 'ETU00008'),
('Rakotondrasoa', 'Lanto', 'ETU00009'),
('Raharimalala', 'Noro', 'ETU000010');