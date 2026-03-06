-- Script de création de la base de données pour Wedding Planner
-- À exécuter dans phpMyAdmin ou MySQL Workbench

-- Créer la base de données
CREATE DATABASE IF NOT EXISTS wedding_planner
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

-- Utiliser la base de données
USE wedding_planner;

-- Créer la table evenements
CREATE TABLE IF NOT EXISTS evenements (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL,
    type ENUM('HENNA', 'WTIYA', 'KATB_EN_SDEK', 'MARIAGE') NOT NULL,
    lieu VARCHAR(255) NOT NULL,
    date_event DATETIME NOT NULL,
    cout DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    notes TEXT,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_user_id (user_id),
    INDEX idx_type (type),
    INDEX idx_date_event (date_event)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;


