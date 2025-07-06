-- Création de la base de données
CREATE DATABASE IF NOT EXISTS bibliotheque;

-- Connexion à la base de données
\c bibliotheque;

-- Table des adhérents (simplifiée)
CREATE TABLE IF NOT EXISTS adherents (
    id SERIAL PRIMARY KEY,
    numero_adherent VARCHAR(20) UNIQUE NOT NULL,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    type_adherent VARCHAR(50) NOT NULL DEFAULT 'etudiant',
    adresse TEXT,
    telephone VARCHAR(20),
    date_inscription DATE DEFAULT CURRENT_DATE,
    statut VARCHAR(20) DEFAULT 'actif',
    quota_actuel INTEGER DEFAULT 0,
    quota_maximum INTEGER DEFAULT 5
);

-- Table des bibliothécaires (simplifiée)
CREATE TABLE IF NOT EXISTS bibliothecaires (
    id SERIAL PRIMARY KEY,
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

-- Table des règles par type d'adhérent
CREATE TABLE IF NOT EXISTS regles_adherents (
    id SERIAL PRIMARY KEY,
    type_adherent VARCHAR(50) NOT NULL UNIQUE,
    duree_emprunt_jours INTEGER NOT NULL DEFAULT 14,
    nombre_prolongations_max INTEGER NOT NULL DEFAULT 2,
    duree_prolongation_jours INTEGER NOT NULL DEFAULT 7,
    amende_par_jour DECIMAL(10,2) NOT NULL DEFAULT 0.50,
    quota_maximum INTEGER NOT NULL DEFAULT 5
);

-- Table des prêts
CREATE TABLE IF NOT EXISTS prets (
    id SERIAL PRIMARY KEY,
    adherent_id INTEGER REFERENCES adherents(id) ON DELETE CASCADE,
    exemplaire_id INTEGER REFERENCES exemplaires(id) ON DELETE CASCADE,
    date_debut DATE NOT NULL,
    date_fin_prevue DATE NOT NULL,
    date_retour_effective DATE,
    type_pret VARCHAR(20) NOT NULL CHECK (type_pret IN ('domicile', 'sur_lieu')),
    statut VARCHAR(20) NOT NULL DEFAULT 'en_cours' CHECK (statut IN ('en_cours', 'retourne', 'en_retard')),
    nombre_prolongations INTEGER DEFAULT 0 CHECK (nombre_prolongations >= 0),
    amende DECIMAL(10,2) DEFAULT 0.0 CHECK (amende >= 0),
    date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    notes TEXT
);

-- Insertion de données de test pour les bibliothécaires
INSERT INTO bibliothecaires (matricule, nom, prenom, fonction) VALUES
('BIB001', 'Dupont', 'Marie', 'Bibliothécaire en chef'),
('BIB002', 'Martin', 'Pierre', 'Bibliothécaire');

-- Insertion de données de test pour les adhérents
INSERT INTO adherents (numero_adherent, nom, prenom, type_adherent, adresse, telephone) VALUES
('ADH001', 'Martin', 'Jean', 'etudiant', '123 Rue de la Paix, Paris', '0123456789'),
('ADH002', 'Bernard', 'Sophie', 'professionnel', '456 Avenue des Champs, Lyon', '0987654321'),
('ADH003', 'Dubois', 'Paul', 'etudiant', '789 Boulevard Central, Marseille', '0555666777');

-- Insertion de données de test pour les livres
INSERT INTO livres (titre, auteur, isbn, annee_publication, nombre_exemplaires, age_minimum, genre, editeur, langue) VALUES
('Le Petit Prince', 'Antoine de Saint-Exupéry', '978-2-07-040850-4', 1943, 3, 8, 'Conte philosophique', 'Gallimard', 'Français'),
('1984', 'George Orwell', '978-2-07-036822-8', 1949, 2, 16, 'Science-fiction', 'Gallimard', 'Français'),
('Harry Potter à l''école des sorciers', 'J.K. Rowling', '978-2-07-054127-0', 1997, 4, 10, 'Fantasy', 'Gallimard', 'Français');

-- Insertion des descriptions pour les livres
INSERT INTO descriptions (livre_id, resume, nombre_pages, format, prix, disponibilite) VALUES
(1, 'Un aviateur rencontre un petit prince venu d''une autre planète...', 96, 'Broché', 6.50, 'Disponible'),
(2, 'Dans un monde totalitaire, Winston Smith travaille au ministère de la Vérité...', 376, 'Poche', 8.90, 'Disponible'),
(3, 'Harry Potter découvre qu''il est un sorcier et part pour Poudlard...', 320, 'Relié', 24.90, 'Disponible');

-- Insertion d'exemplaires pour les livres
INSERT INTO exemplaires (livre_id, numero_exemplaire, code_barre, etat, localisation, statut) VALUES
-- Exemplaires pour Le Petit Prince
(1, '978-2-07-040850-4-001', '9782070408504001', 'Neuf', 'Rayon Jeunesse', 'disponible'),
(1, '978-2-07-040850-4-002', '9782070408504002', 'Bon', 'Rayon Jeunesse', 'disponible'),
(1, '978-2-07-040850-4-003', '9782070408504003', 'Bon', 'Rayon Jeunesse', 'disponible'),

-- Exemplaires pour 1984
(2, '978-2-07-036822-8-001', '9782070368228001', 'Neuf', 'Rayon Littérature', 'disponible'),
(2, '978-2-07-036822-8-002', '9782070368228002', 'Bon', 'Rayon Littérature', 'disponible'),

-- Exemplaires pour Harry Potter
(3, '978-2-07-054127-0-001', '9782070541270001', 'Neuf', 'Rayon Jeunesse', 'disponible'),
(3, '978-2-07-054127-0-002', '9782070541270002', 'Neuf', 'Rayon Jeunesse', 'disponible'),
(3, '978-2-07-054127-0-003', '9782070541270003', 'Bon', 'Rayon Jeunesse', 'disponible'),
(3, '978-2-07-054127-0-004', '9782070541270004', 'Bon', 'Rayon Jeunesse', 'disponible');

-- Insertion des règles par type d'adhérent
INSERT INTO regles_adherents (type_adherent, duree_emprunt_jours, nombre_prolongations_max, duree_prolongation_jours, amende_par_jour, quota_maximum) VALUES
('etudiant', 21, 2, 7, 0.50, 5),
('professionnel', 30, 3, 14, 1.00, 10),
('anonyme', 14, 1, 7, 0.25, 3);
