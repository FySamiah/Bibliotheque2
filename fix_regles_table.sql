-- Script pour corriger la table regles_adherents
-- Supprimer la table existante si elle existe
DROP TABLE IF EXISTS regles_adherents CASCADE;

-- Recréer la table avec le bon schéma
CREATE TABLE regles_adherents (
    id SERIAL PRIMARY KEY,
    type_adherent VARCHAR(50) NOT NULL UNIQUE,
    duree_emprunt_jours INTEGER NOT NULL DEFAULT 14,
    nombre_prolongations_max INTEGER NOT NULL DEFAULT 2,
    duree_prolongation_jours INTEGER NOT NULL DEFAULT 7,
    amende_par_jour DECIMAL(10,2) NOT NULL DEFAULT 0.50,
    quota_maximum INTEGER NOT NULL DEFAULT 5
);

-- Insérer les données de test
INSERT INTO regles_adherents (type_adherent, duree_emprunt_jours, nombre_prolongations_max, duree_prolongation_jours, amende_par_jour, quota_maximum) VALUES
('etudiant', 21, 2, 7, 0.50, 5),
('professionnel', 30, 3, 14, 1.00, 10),
('anonyme', 14, 1, 7, 0.25, 3); 