-- Script d'initialisation de la base de données MySQL pour dossiermedical-service
-- À exécuter dans phpMyAdmin (XAMPP)

-- Créer la base de données si elle n'existe pas
CREATE DATABASE IF NOT EXISTS pedialink_dossiermedical 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

-- Utiliser la base de données
USE pedialink_dossiermedical;

-- Les tables seront créées automatiquement par Hibernate (ddl-auto: update)
-- Ce script est fourni pour référence et pour créer la base manuellement si nécessaire

-- Table consultations
CREATE TABLE IF NOT EXISTS consultations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id VARCHAR(255) NOT NULL,
    medecin_id VARCHAR(255) NOT NULL,
    date_rendez_vous DATETIME,
    motif_consultation VARCHAR(1000),
    observations_cliniques VARCHAR(2000),
    diagnostic VARCHAR(1000),
    recommandations VARCHAR(2000),
    compte_rendu VARCHAR(5000),
    statut VARCHAR(50),
    created_at DATETIME,
    updated_at DATETIME,
    INDEX idx_patient (patient_id),
    INDEX idx_medecin (medecin_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table dialyses
CREATE TABLE IF NOT EXISTS dialyses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id VARCHAR(255) NOT NULL,
    medecin_id VARCHAR(255) NOT NULL,
    consultation_id VARCHAR(255),
    date_seance DATETIME,
    type_dialyse VARCHAR(50),
    duree_seance DOUBLE,
    debit_sanguin DOUBLE,
    debit_dialysat DOUBLE,
    ultrafiltration DOUBLE,
    anticoagulation VARCHAR(255),
    acces_vasculaire VARCHAR(500),
    complications VARCHAR(2000),
    observations VARCHAR(2000),
    statut VARCHAR(50),
    created_at DATETIME,
    updated_at DATETIME,
    INDEX idx_patient (patient_id),
    INDEX idx_medecin (medecin_id),
    INDEX idx_consultation (consultation_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table examens
CREATE TABLE IF NOT EXISTS examens (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id VARCHAR(255) NOT NULL,
    medecin_id VARCHAR(255) NOT NULL,
    consultation_id VARCHAR(255),
    type_examen VARCHAR(50),
    nom_examen VARCHAR(255) NOT NULL,
    date_examen DATETIME,
    resultats VARCHAR(5000),
    interpretation VARCHAR(2000),
    laboratoire VARCHAR(255),
    fichier_url VARCHAR(500),
    created_at DATETIME,
    updated_at DATETIME,
    INDEX idx_patient (patient_id),
    INDEX idx_medecin (medecin_id),
    INDEX idx_consultation (consultation_id),
    INDEX idx_type (type_examen)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Données de test (optionnel)
-- Vous pouvez décommenter ces lignes pour insérer des données de test

/*
INSERT INTO consultations (patient_id, medecin_id, date_rendez_vous, motif_consultation, statut, created_at, updated_at)
VALUES 
('patient-001', 'medecin-001', NOW(), 'Consultation de routine', 'PLANIFIEE', NOW(), NOW()),
('patient-002', 'medecin-001', NOW(), 'Suivi post-opératoire', 'EN_COURS', NOW(), NOW());

INSERT INTO examens (patient_id, medecin_id, nom_examen, type_examen, date_examen, created_at, updated_at)
VALUES 
('patient-001', 'medecin-001', 'Analyse de sang complète', 'BIOLOGIQUE', NOW(), NOW(), NOW()),
('patient-002', 'medecin-001', 'Radiographie thoracique', 'IMAGERIE', NOW(), NOW(), NOW());
*/

SELECT 'Base de données pedialink_dossiermedical créée avec succès!' AS message;
