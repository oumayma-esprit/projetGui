-- Script de création des tables pour le module Dîner de Mariage
-- À exécuter dans phpMyAdmin ou MySQL Workbench

USE wedding_planner;

-- Créer la table diners
CREATE TABLE IF NOT EXISTS diners (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL,
    type ENUM('TRADITIONNEL', 'MODERNE', 'MIXTE') NOT NULL,
    nombre_serveurs INT NOT NULL DEFAULT 0,
    reduction DECIMAL(5, 2) NOT NULL DEFAULT 0.00,
    total DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_user_id (user_id),
    INDEX idx_type (type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Créer la table plats
CREATE TABLE IF NOT EXISTS plats (
    id VARCHAR(36) PRIMARY KEY,
    diner_id VARCHAR(36) NOT NULL,
    nom VARCHAR(255) NOT NULL,
    prix DECIMAL(10, 2) NOT NULL,
    type_plat ENUM('ENTREE', 'PLAT_PRINCIPAL', 'DESSERT') NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (diner_id) REFERENCES diners(id) ON DELETE CASCADE,
    INDEX idx_diner_id (diner_id),
    INDEX idx_type_plat (type_plat)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

