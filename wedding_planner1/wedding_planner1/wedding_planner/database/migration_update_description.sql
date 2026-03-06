-- Script de migration pour ajouter le support du champ description
-- À exécuter UNIQUEMENT si vous avez déjà créé la table evenements
-- Si vous créez la base pour la première fois, utilisez create_database.sql

USE wedding_planner;

-- Vérifier si la colonne description existe déjà
-- Si elle n'existe pas, l'ajouter (déjà présente dans le script initial, donc cette commande ne fera rien si elle existe)
ALTER TABLE evenements 
ADD COLUMN IF NOT EXISTS description TEXT AFTER notes;

-- Note: Si vous obtenez une erreur "Duplicate column name", c'est normal,
-- cela signifie que la colonne existe déjà et vous n'avez rien à faire.

