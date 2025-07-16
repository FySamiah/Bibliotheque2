DROP DATABASE bibliotheque;

CREATE DATABASE IF NOT EXISTS bibliotheque;

-- Connexion à la base de données
\c bibliotheque;

-- Table des utilisateurs
CREATE TABLE IF NOT EXISTS utilisateurs (
    id SERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    mot_de_passe VARCHAR(255) NOT NULL,
    email VARCHAR(100) UNIQUE,
    date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table des adhérents
CREATE TABLE IF NOT EXISTS adherents (
    id SERIAL PRIMARY KEY,
    utilisateur_id INTEGER REFERENCES utilisateurs(id) ON DELETE CASCADE,
    numero_adherent VARCHAR(20) UNIQUE NOT NULL,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    adresse TEXT,
    telephone VARCHAR(20),
    date_inscription DATE DEFAULT CURRENT_DATE,
    statut VARCHAR(20) DEFAULT 'actif'
);

-- Table des bibliothécaires (admins)
CREATE TABLE IF NOT EXISTS bibliothecaires (
    id SERIAL PRIMARY KEY,
    utilisateur_id INTEGER REFERENCES utilisateurs(id) ON DELETE CASCADE,
    matricule VARCHAR(20) UNIQUE NOT NULL,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    fonction VARCHAR(100),
    date_embauche DATE DEFAULT CURRENT_DATE
);

-- Table des livres
CREATE TABLE IF NOT EXISTS livres (
    id SERIAL PRIMARY KEY,
    titre VARCHAR(255) NOT NULL,
    auteur VARCHAR(255) NOT NULL,
    isbn VARCHAR(50) UNIQUE NOT NULL,
    annee_publication INTEGER CHECK (annee_publication >= 1 AND annee_publication <= 2025),
    nombre_exemplaires INTEGER DEFAULT 0 CHECK (nombre_exemplaires >= 0),
    age_minimum INTEGER DEFAULT 0 CHECK (age_minimum >= 0),
    genre VARCHAR(100),
    editeur VARCHAR(100),
    langue VARCHAR(50) DEFAULT 'Français',
    date_ajout DATE DEFAULT CURRENT_DATE
);

-- Table des descriptions
CREATE TABLE IF NOT EXISTS descriptions (
    id SERIAL PRIMARY KEY,
    livre_id INTEGER REFERENCES livres(id) ON DELETE CASCADE,
    resume TEXT,
    mots_cles VARCHAR(255),
    nombre_pages INTEGER CHECK (nombre_pages > 0),
    format VARCHAR(50),
    prix DECIMAL(10,2) CHECK (prix >= 0),
    disponibilite VARCHAR(50) DEFAULT 'Disponible', 
    notes TEXT
);

-- Table des exemplaires
CREATE TABLE IF NOT EXISTS exemplaires (
    id SERIAL PRIMARY KEY,
    livre_id INTEGER REFERENCES livres(id) ON DELETE CASCADE,
    numero_exemplaire VARCHAR(50) UNIQUE NOT NULL,
    code_barre VARCHAR(100) UNIQUE NOT NULL,
    etat VARCHAR(50) DEFAULT 'Neuf', -- Neuf, Bon, Moyen, Mauvais
    localisation VARCHAR(100), -- Rayon, étagère, etc.
    date_acquisition DATE DEFAULT CURRENT_DATE,
    statut VARCHAR(50) DEFAULT 'disponible', -- disponible, emprunte, reserve, en_reparation, perdu, retire
    notes TEXT
);

-- Table des réservations
CREATE TABLE IF NOT EXISTS reservation (
    id SERIAL PRIMARY KEY,
    adherent_id INTEGER NOT NULL REFERENCES adherents(id),
    livre_id INTEGER NOT NULL REFERENCES livres(id),
    date_reservation DATE NOT NULL DEFAULT CURRENT_DATE,
    statut VARCHAR(30) NOT NULL DEFAULT 'en_attente', -- en_attente, validee, annulee, expiree
    motif_annulation VARCHAR(255),
    date_validation DATE,
    date_annulation DATE
);

-- Table des statuts de réservation (historique)
CREATE TABLE IF NOT EXISTS reservation_statut (
    id SERIAL PRIMARY KEY,
    reservation_id INTEGER NOT NULL REFERENCES reservation(id) ON DELETE CASCADE,
    statut VARCHAR(30) NOT NULL, -- en_attente, validee, annulee, expiree
    date_statut TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    motif VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS pret (
    id SERIAL PRIMARY KEY,
    adherent_id INTEGER NOT NULL REFERENCES adherents(id),
    exemplaire_id INTEGER NOT NULL REFERENCES exemplaires(id),
    date_debut DATE NOT NULL,
    date_fin_prevue DATE NOT NULL,
    date_retour_effective DATE,
    type_pret VARCHAR(30) NOT NULL, -- domicile, sur_lieu, etc.
    statut VARCHAR(30) NOT NULL DEFAULT 'en_cours', -- en_cours, retourne, en_retard, etc.
    nombre_prolongations INTEGER DEFAULT 0,
    amende DECIMAL(10,2) DEFAULT 0,
    notes TEXT,
    reservation_id INTEGER REFERENCES reservation(id),
    date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS penalites (
    adherent_id VARCHAR(20), -- numéro d'adhérent
    nb_jours_penalite INTEGER
);

CREATE TABLE IF NOT EXISTS penalite_historique (
    id SERIAL PRIMARY KEY,
    adherent_id VARCHAR(20) REFERENCES adherents(numero_adherent),
    date_debut DATE NOT NULL,
    date_fin DATE NOT NULL,
    pret_id INTEGER REFERENCES pret(id),
    statut VARCHAR(20) DEFAULT 'active' -- active, terminee
);

CREATE TABLE IF NOT EXISTS abonnements (
    id SERIAL PRIMARY KEY,
    adherent_id VARCHAR(20) REFERENCES adherents(numero_adherent),
    date_debut DATE NOT NULL,
    date_fin DATE NOT NULL,
    validite_abonnement VARCHAR(5) -- 'OK' ou 'KO'
);

CREATE TABLE IF NOT EXISTS quota (
    adherent_id VARCHAR(20) PRIMARY KEY,
    livres_empruntes INTEGER,
    jours_pret INTEGER,
    reservation_livres INTEGER,
    prolongement_pret INTEGER
);

INSERT INTO quota (adherent_id, livres_empruntes, jours_pret, reservation_livres, prolongement_pret) VALUES
('ETU001', 2, 7, 1, 3),
('ETU002', 2, 7, 1, 3),
('ETU003', 2, 7, 1, 3),
('ENS001', 3, 9, 2, 5),
('ENS002', 3, 9, 2, 5),
('ENS003', 3, 9, 2, 5),
('PROF001', 4, 12, 3, 7),
('PROF002', 4, 12, 3, 7);

-- Ajouter un admin avec matricule 'admin'
INSERT INTO bibliothecaires (matricule, nom, prenom, fonction) VALUES ('admin', 'Admin', 'Test', 'Administrateur');

-- Ajouter un adhérent avec numero_adherent 'adherent1'
INSERT INTO adherents (numero_adherent, nom, prenom, type_adherent, statut) VALUES ('adherent1', 'Adhérent', 'Test', 'etudiant', 'actif');

-- Insertion de données de test
INSERT INTO adherents (numero_adherent, nom, prenom, type_adherent, statut)
VALUES
('ETU001', 'Bensaid', 'Amine', 'etudiant', 'actif'),
('ETU002', 'El Khatabi', 'Sarah', 'etudiant', 'actif'),
('ETU003', 'Moujahid', 'Youssef', 'etudiant', 'actif'),
('ENS001', 'Benali', 'Nadia', 'enseignant', 'actif'),
('ENS002', 'Haddadi', 'Karim', 'enseignant', 'actif'),
('ENS003', 'Touhami', 'Salima', 'enseignant', 'actif'),
('PROF001', 'El Mansouri', 'Rachid', 'professionnel', 'actif'),
('PROF002', 'Zerouali', 'Amina', 'professionnel', 'actif');

INSERT INTO livres (titre, auteur, isbn, genre, langue) VALUES
('Les Miserables', 'Victor Hugo', '9782070409189', 'Litterature classique', 'Francais'),
('LEtranger', 'Albert Camus', '9782070360022', 'Philosophie', 'Francais'),
('Harry Potter a lecole des sorciers', 'J.K. Rowling', '9782070643026', 'Jeunesse / Fantastique', 'Francais');


-- Ajoute les exemplaires (en supposant que les IDs de livres sont 1, 2, 3)
INSERT INTO exemplaires (livre_id, numero_exemplaire, code_barre, statut) VALUES
(1, 'MIS001', 'CB-MIS001', 'disponible'),
(1, 'MIS002', 'CB-MIS002', 'disponible'),
(1, 'MIS003', 'CB-MIS003', 'disponible'),
(2, 'ETR001', 'CB-ETR001', 'disponible'),
(2, 'ETR002', 'CB-ETR002', 'disponible'),
(3, 'HAR001', 'CB-HAR001', 'disponible');


CREATE TABLE IF NOT EXISTS jours_feries (date_ferie DATE PRIMARY KEY);
INSERT INTO jours_feries (date_ferie) VALUES
('2025-07-13'), ('2025-07-20'), ('2025-07-27'), ('2025-08-03'), ('2025-08-10'), ('2025-08-17'), ('2025-07-26'), ('2025-07-19');

CREATE TABLE IF NOT EXISTS penalites (adherent_id VARCHAR(20), nb_jours_penalite INTEGER);
INSERT INTO penalites (adherent_id, nb_jours_penalite) VALUES
('ETU001', 10), ('ETU002', 10), ('ETU003', 10), ('ENS001', 8), ('ENS002', 8), ('ENS003', 8), ('PROF001', 8), ('PROF002', 8);

INSERT INTO penalites (adherent_id, nb_jours_penalite) VALUES
('ETU001', 10),
('ETU002', 10),
('ETU003', 10),
('ENS001', 9),
('ENS002', 9),
('ENS003', 9),
('PROF001', 8),
('PROF002', 8);

INSERT INTO abonnements (adherent_id, date_debut, date_fin, validite_abonnement) VALUES
('ETU001', '2025-02-01', '2025-07-24', 'OK'),
('ETU002', '2025-02-01', '2025-07-01', 'KO'),
('ETU003', '2025-04-01', '2025-12-01', 'OK'),
('ENS001', '2025-07-01', '2026-07-01', 'OK'),
('ENS002', '2025-08-01', '2026-05-01', 'KO'),
('ENS003', '2025-07-01', '2026-06-01', 'OK'),
('PROF001', '2025-06-01', '2025-12-01', 'OK'),
('PROF002', '2024-10-01', '2025-06-01', 'KO');

package com.example.Biblio2.repository;

import com.example.Biblio2.model.Quota;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuotaRepository extends JpaRepository<Quota, String> {
    Quota findByAdherentId(String adherentId);
}
