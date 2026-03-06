# Guide de création de la base de données - Wedding Planner

## Prérequis
- XAMPP installé et démarré
- MySQL/MariaDB actif dans XAMPP

---

## Étapes détaillées pour créer la base de données

### Étape 1 : Démarrer XAMPP

1. **Ouvrir le Panneau de Contrôle XAMPP**
   - Double-cliquez sur l'icône XAMPP dans le menu Démarrer
   - Ou naviguez vers `C:\xampp\xampp-control.exe`

2. **Démarrer les services nécessaires**
   - Cliquez sur **"Start"** pour **Apache** (optionnel, pour phpMyAdmin)
   - Cliquez sur **"Start"** pour **MySQL**
   - Vérifiez que les deux services sont en vert (actifs)

---

### Étape 2 : Accéder à phpMyAdmin

1. **Ouvrir phpMyAdmin dans votre navigateur**
   - Ouvrez votre navigateur web (Chrome, Firefox, Edge, etc.)
   - Tapez dans la barre d'adresse : `http://localhost/phpmyadmin`
   - Ou : `http://127.0.0.1/phpmyadmin`

2. **Se connecter**
   - **Nom d'utilisateur** : `root`
   - **Mot de passe** : (laissez vide par défaut)
   - Cliquez sur **"Exécuter"** ou appuyez sur Entrée

---

### Étape 3 : Créer la base de données

#### Méthode 1 : Via l'interface phpMyAdmin (Recommandé)

1. **Créer la base de données**
   - Dans le menu de gauche, cliquez sur **"Nouvelle base de données"** ou **"New"**
   - Dans le champ **"Nom de la base de données"**, tapez : `wedding_planner`
   - Dans **"Interclassement"**, sélectionnez : `utf8mb4_unicode_ci`
   - Cliquez sur **"Créer"** ou **"Create"**

2. **Vérifier la création**
   - La base de données `wedding_planner` devrait apparaître dans le menu de gauche

#### Méthode 2 : Via SQL (Alternative)

1. **Ouvrir l'onglet SQL**
   - Cliquez sur l'onglet **"SQL"** en haut de la page

2. **Exécuter la commande**
   - Copiez et collez cette commande :
   ```sql
   CREATE DATABASE IF NOT EXISTS wedding_planner
   CHARACTER SET utf8mb4
   COLLATE utf8mb4_unicode_ci;
   ```
   - Cliquez sur **"Exécuter"** ou **"Go"**

---

### Étape 4 : Créer la table `evenements`

#### Méthode 1 : Via l'interface phpMyAdmin

1. **Sélectionner la base de données**
   - Cliquez sur `wedding_planner` dans le menu de gauche

2. **Créer une nouvelle table**
   - Cliquez sur l'onglet **"SQL"** en haut
   - Copiez tout le contenu du fichier `create_database.sql`
   - Collez-le dans la zone de texte SQL
   - Cliquez sur **"Exécuter"** ou **"Go"**

#### Méthode 2 : Via le script SQL fourni

1. **Ouvrir le fichier SQL**
   - Ouvrez le fichier `database/create_database.sql` dans un éditeur de texte

2. **Copier le contenu**
   - Sélectionnez tout le contenu (Ctrl+A) et copiez (Ctrl+C)

3. **Exécuter dans phpMyAdmin**
   - Dans phpMyAdmin, sélectionnez la base `wedding_planner`
   - Cliquez sur l'onglet **"SQL"**
   - Collez le contenu (Ctrl+V)
   - Cliquez sur **"Exécuter"**

---

### Étape 5 : Vérifier la création

1. **Vérifier la table**
   - Dans le menu de gauche, cliquez sur `wedding_planner`
   - Vous devriez voir la table `evenements` dans la liste

2. **Vérifier la structure**
   - Cliquez sur la table `evenements`
   - Cliquez sur l'onglet **"Structure"**
   - Vérifiez que les colonnes suivantes existent :
     - `id` (VARCHAR(36))
     - `user_id` (VARCHAR(36))
     - `type` (ENUM)
     - `lieu` (VARCHAR(255))
     - `date_event` (DATETIME)
     - `cout` (DECIMAL)
     - `notes` (TEXT)
     - `description` (TEXT)

---

### Étape 6 : Vérifier la configuration Java

1. **Vérifier le fichier de configuration**
   - Ouvrez `src/main/java/utils/DBConfig.java`
   - Vérifiez que les paramètres sont corrects :
     ```java
     URL = "jdbc:mysql://localhost:3306/wedding_planner"
     USER = "root"
     PASSWORD = ""  // Laissez vide si pas de mot de passe
     ```

2. **Si vous avez un mot de passe MySQL**
   - Modifiez `PASSWORD = "votre_mot_de_passe"` dans `DBConfig.java`

---

## Résolution de problèmes

### Problème : "Access denied for user 'root'@'localhost'"

**Solution :**
- Vérifiez que le mot de passe dans `DBConfig.java` correspond à votre mot de passe MySQL
- Ou réinitialisez le mot de passe MySQL dans XAMPP

### Problème : "Unknown database 'wedding_planner'"

**Solution :**
- Vérifiez que vous avez bien créé la base de données (Étape 3)
- Vérifiez que le nom est exactement `wedding_planner` (sensible à la casse)

### Problème : "Table 'evenements' doesn't exist"

**Solution :**
- Vérifiez que vous avez exécuté le script SQL de création de table (Étape 4)
- Vérifiez que vous êtes dans la bonne base de données

### Problème : MySQL ne démarre pas dans XAMPP

**Solution :**
- Vérifiez qu'aucun autre service MySQL n'est en cours d'exécution
- Vérifiez les ports dans la configuration XAMPP (par défaut : 3306)
- Redémarrez XAMPP en tant qu'administrateur

---

## Test de connexion

Pour tester si tout fonctionne :

1. **Lancer votre application Java**
2. **Vérifier les logs**
   - Si vous voyez "Erreur connexion DB", vérifiez les paramètres de connexion
   - Si aucune erreur, la connexion est réussie !

---

## Structure de la table `evenements`

| Colonne      | Type          | Description                    |
|--------------|---------------|--------------------------------|
| id           | VARCHAR(36)   | Identifiant unique (UUID)      |
| user_id      | VARCHAR(36)   | ID de l'utilisateur            |
| type         | ENUM          | Type d'événement               |
| lieu         | VARCHAR(255)  | Lieu de l'événement            |
| date_event   | DATETIME      | Date et heure de l'événement   |
| cout         | DECIMAL(10,2) | Coût de l'événement            |
| notes        | TEXT          | Notes supplémentaires          |
| description  | TEXT          | Description de l'événement     |
| created_at   | TIMESTAMP     | Date de création               |
| updated_at   | TIMESTAMP     | Date de mise à jour            |

---

## Commandes SQL utiles

### Voir toutes les données
```sql
SELECT * FROM evenements;
```

### Supprimer toutes les données (ATTENTION !)
```sql
DELETE FROM evenements;
```

### Supprimer la table (ATTENTION !)
```sql
DROP TABLE evenements;
```

### Supprimer la base de données (ATTENTION !)
```sql
DROP DATABASE wedding_planner;
```

---

**✅ Une fois ces étapes terminées, votre base de données sera prête à être utilisée par votre application Java !**

