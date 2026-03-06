# Guide de Démarrage Rapide - Wedding Planner JavaFX

## 🚀 Lancement Rapide avec IntelliJ IDEA

### Étape 1 : Ouvrir le Projet
1. Ouvrez IntelliJ IDEA
2. File > Open
3. Sélectionnez le dossier : `C:\Users\MSI\Desktop\java_project\wedding_planner1\wedding_planner`
4. Cliquez sur OK

### Étape 2 : Charger les Dépendances Maven
1. IntelliJ détectera automatiquement le fichier `pom.xml`
2. Un message apparaîtra en bas à droite : "Maven projects need to be imported"
3. Cliquez sur "Import Changes" ou "Enable Auto-Import"
4. Attendez que Maven télécharge les dépendances JavaFX (cela peut prendre quelques minutes)

### Étape 3 : Lancer l'Application
1. Ouvrez le fichier : `src/main/java/ui/WeddingPlannerApp.java`
2. Cliquez droit sur le fichier
3. Sélectionnez "Run 'WeddingPlannerApp.main()'"

OU

1. Ouvrez le panneau Maven (View > Tool Windows > Maven)
2. Dépliez : wedding_planner > Plugins > javafx
3. Double-cliquez sur "javafx:run"

## 📋 Interfaces Disponibles

### Menu Principal
- Bouton "Gestion des Événements" → Ouvre l'interface des événements
- Bouton "Gestion des Invités" → Ouvre l'interface des invités
- Bouton "Quitter" → Ferme l'application

### Interface Événements
**Colonnes du tableau :**
- Type (HENNA, WTIYA, KATB_EN_SDEK, MARIAGE)
- Lieu
- Date (format: dd/MM/yyyy HH:mm)
- Coût (TND)
- Notes

**Actions :**
- ➕ Ajouter : Crée un nouvel événement
- ✏️ Modifier : Modifie l'événement sélectionné
- 🗑️ Supprimer : Supprime l'événement (avec confirmation)
- 🔄 Rafraîchir : Recharge la liste

### Interface Invités
**Colonnes du tableau :**
- Nom
- Téléphone
- Email
- Statut (INVITE, CONFIRME, REFUSE)
- Accompagnants (0-10)
- Notes

**Actions :**
- ➕ Ajouter : Crée un nouvel invité
- ✏️ Modifier : Modifie l'invité sélectionné
- 🗑️ Supprimer : Supprime l'invité (avec confirmation)
- 🔍 Filtrer : Filtre par statut
- 🔄 Rafraîchir : Recharge la liste complète

## ⚠️ Points Importants

### Format de Date pour les Événements
- **Format obligatoire :** `dd/MM/yyyy HH:mm`
- **Exemple :** `25/12/2026 18:00`

### Validation des Champs
Les champs marqués d'un astérisque (*) sont obligatoires :
- **Événements :** Type, Lieu, Date, Coût
- **Invités :** Nom, Téléphone, Statut

### Base de Données
Assurez-vous que :
1. MySQL est démarré
2. La base de données est créée (scripts dans `database/`)
3. Les paramètres de connexion sont corrects dans `utils/DBConfig.java`

## 🎨 Couleurs de l'Interface

- **Menu Principal :** Bleu (#3498db)
- **Gestion Événements :** Bleu (#3498db)
- **Gestion Invités :** Vert (#2ecc71)
- **Bouton Ajouter :** Vert (#2ecc71)
- **Bouton Modifier :** Orange (#f39c12)
- **Bouton Supprimer :** Rouge (#e74c3c)
- **Bouton Rafraîchir :** Gris (#95a5a6)

## 🔧 En cas de Problème

### Les dépendances JavaFX ne se chargent pas
```
Solution :
1. File > Invalidate Caches > Invalidate and Restart
2. Clic droit sur pom.xml > Maven > Reload Project
```

### Erreur "Cannot resolve symbol 'javafx'"
```
Solution :
1. Vérifiez que Maven a téléchargé les dépendances
2. View > Tool Windows > Maven
3. Cliquez sur l'icône de rafraîchissement (🔄)
```

### L'application ne démarre pas
```
Solution :
1. Vérifiez la configuration Java (File > Project Structure)
2. SDK doit être Java 21 ou supérieur
3. Language level doit être compatible
```

### Erreur de base de données
```
Solution :
1. Vérifiez que MySQL est démarré
2. Ouvrez utils/DBConfig.java
3. Vérifiez : URL, USER, PASSWORD
```

## 📦 Fichiers Créés

### Nouveaux packages et classes :
```
src/main/java/ui/
├── WeddingPlannerApp.java           # Application principale
└── controller/
    ├── MainMenuController.java      # Contrôleur menu principal
    ├── EvenementController.java     # Contrôleur événements
    └── InviteController.java        # Contrôleur invités

src/main/resources/fxml/
├── MainMenu.fxml                    # Interface menu principal
├── EvenementView.fxml               # Interface événements
└── InviteView.fxml                  # Interface invités
```

### Modifications :
- `pom.xml` : Ajout des dépendances JavaFX et plugin javafx-maven

## ✅ Checklist de Vérification

Avant de lancer l'application :
- [ ] IntelliJ IDEA ouvert avec le projet
- [ ] Maven a chargé toutes les dépendances
- [ ] Aucune erreur de compilation
- [ ] MySQL est démarré
- [ ] Base de données créée et configurée

## 🎯 Prochaines Étapes

Une fois l'application lancée :
1. Testez le menu principal
2. Ajoutez quelques événements
3. Ajoutez quelques invités
4. Testez les fonctions de modification
5. Testez le filtrage des invités
6. Testez les suppressions

Bonne utilisation ! 🎉
