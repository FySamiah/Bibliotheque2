-- Création de la base de données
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
    statut VARCHAR(20) DEFAULT 'actif',
    type_adherent VARCHAR(50) DEFAULT 'anonyme',
    quota_maximum INTEGER DEFAULT 3 CHECK (quota_maximum > 0),
    quota_actuel INTEGER DEFAULT 0 CHECK (quota_actuel >= 0)
);
-- Ajouter les nouvelles colonnes à la table adherents existante
ALTER TABLE adherents ADD COLUMN IF NOT EXISTS type_adherent VARCHAR(50) DEFAULT 'anonyme';
ALTER TABLE adherents ADD COLUMN IF NOT EXISTS quota_maximum INTEGER DEFAULT 3 CHECK (quota_maximum > 0);
ALTER TABLE adherents ADD COLUMN IF NOT EXISTS quota_actuel INTEGER DEFAULT 0 CHECK (quota_actuel >= 0);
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

-- Table des règles par type d'adhérent
CREATE TABLE IF NOT EXISTS regles_adherents (
    id SERIAL PRIMARY KEY,
    type_adherent VARCHAR(50) UNIQUE NOT NULL,
    quota_maximum INTEGER NOT NULL CHECK (quota_maximum > 0),
    duree_emprunt_jours INTEGER NOT NULL CHECK (duree_emprunt_jours > 0),
    duree_prolongation_jours INTEGER DEFAULT 7 CHECK (duree_prolongation_jours > 0),
    nombre_prolongations_max INTEGER DEFAULT 2 CHECK (nombre_prolongations_max >= 0),
    amende_par_jour_retard DECIMAL(5,2) DEFAULT 0.50 CHECK (amende_par_jour_retard >= 0),
    actif BOOLEAN DEFAULT true
);

-- Insertion de données de test
INSERT INTO utilisateurs (nom, mot_de_passe, email) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa', 'admin@bibliotheque.com'),
('adherent1', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa', 'adherent1@email.com'),
('adherent2', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa', 'adherent2@email.com');

INSERT INTO bibliothecaires (utilisateur_id, matricule, nom, prenom, fonction) VALUES
(1, 'BIB001', 'Dupont', 'Marie', 'Bibliothécaire en chef');

INSERT INTO adherents (utilisateur_id, numero_adherent, nom, prenom, adresse, telephone, type_adherent, quota_maximum, quota_actuel) VALUES
(2, 'ADH001', 'Martin', 'Jean', '123 Rue de la Paix, Paris', '0123456789', 'etudiant', 5, 0),
(3, 'ADH002', 'Bernard', 'Sophie', '456 Avenue des Champs, Lyon', '0987654321', 'professionnel', 8, 0);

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

-- Exemplaires pour 1984
(2, '978-2-07-036822-8-001', '9782070368228001', 'Neuf', 'Rayon Littérature', 'disponible'),
(2, '978-2-07-036822-8-002', '9782070368228002', 'Bon', 'Rayon Littérature', 'disponible'),

-- Exemplaires pour Harry Potter
(3, '978-2-07-054127-0-001', '9782070541270001', 'Neuf', 'Rayon Jeunesse', 'disponible'),
(3, '978-2-07-054127-0-002', '9782070541270002', 'Neuf', 'Rayon Jeunesse', 'disponible'),
(3, '978-2-07-054127-0-003', '9782070541270003', 'Bon', 'Rayon Jeunesse', 'disponible'),
(3, '978-2-07-054127-0-004', '9782070541270004', 'Bon', 'Rayon Jeunesse', 'disponible');
