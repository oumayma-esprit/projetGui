# Wedding Planner - Application JavaFX

## Description
Application de gestion d'événements de mariage avec interfaces graphiques pour gérer les événements et les invités.

## Fonctionnalités Implémentées

### ✅ Gestion des Événements
- Interface graphique complète avec TableView
- Ajouter, modifier, supprimer des événements
- Types d'événements : HENNA, WTIYA, KATB_EN_SDEK, MARIAGE
- Champs : Type, Lieu, Date/Heure, Coût, Notes
- Validation des données
- Confirmation avant suppression

### ✅ Gestion des Invités
- Interface graphique complète avec TableView
- Ajouter, modifier, supprimer des invités
- Statuts : INVITE, CONFIRME, REFUSE
- Champs : Nom, Téléphone, Email, Statut, Accompagnants, Notes
- Filtrage par statut
- Validation des données
- Confirmation avant suppression

## Structure du Projet

```
wedding_planner/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── ui/
│   │   │   │   ├── WeddingPlannerApp.java        # Application principale JavaFX
│   │   │   │   └── controller/
│   │   │   │       ├── MainMenuController.java    # Contrôleur du menu principal
│   │   │   │       ├── EvenementController.java   # Contrôleur des événements
│   │   │   │       └── InviteController.java      # Contrôleur des invités
│   │   │   ├── service/                           # Services métier
│   │   │   ├── dao/                               # Data Access Objects
│   │   │   ├── entite/                            # Entités (modèles)
│   │   │   └── utils/                             # Utilitaires (DataSource, etc.)
│   │   └── resources/
│   │       └── fxml/
│   │           ├── MainMenu.fxml                  # Interface du menu principal
│   │           ├── EvenementView.fxml             # Interface de gestion des événements
│   │           └── InviteView.fxml                # Interface de gestion des invités
│   └── test/
└── pom.xml                                         # Configuration Maven
```

## Prérequis

1. **Java JDK 21 ou supérieur**
2. **Maven** (pour la gestion des dépendances)
3. **MySQL** (pour la base de données)
4. **JavaFX 21** (géré automatiquement par Maven)

## Installation et Configuration

### 1. Installation de Maven (si nécessaire)
- Téléchargez Maven depuis : https://maven.apache.org/download.cgi
- Extrayez l'archive et ajoutez le dossier `bin` au PATH système
- Vérifiez l'installation : `mvn -version`

### 2. Configuration de la Base de Données
1. Créez la base de données MySQL en exécutant les scripts dans le dossier `database/`
2. Configurez les paramètres de connexion dans `src/main/java/utils/DBConfig.java`

### 3. Compilation du Projet

#### Option A : Avec Maven (Recommandé)
```bash
cd C:\Users\MSI\Desktop\java_project\wedding_planner1\wedding_planner
mvn clean install
```

#### Option B : Avec IntelliJ IDEA
1. Ouvrez le projet dans IntelliJ IDEA
2. IntelliJ détectera automatiquement le fichier `pom.xml`
3. Cliquez sur "Load Maven Project" ou "Enable Auto-Import"
4. Attendez que Maven télécharge toutes les dépendances

## Lancement de l'Application

### Option 1 : Avec Maven
```bash
mvn javafx:run
```

### Option 2 : Avec IntelliJ IDEA
1. Ouvrez le fichier `src/main/java/ui/WeddingPlannerApp.java`
2. Cliquez droit et sélectionnez "Run 'WeddingPlannerApp.main()'"

### Option 3 : Ligne de commande Java
```bash
java --module-path "PATH_TO_JAVAFX_LIB" --add-modules javafx.controls,javafx.fxml -cp target/classes ui.WeddingPlannerApp
```

## Utilisation

### Menu Principal
Au lancement, vous verrez le menu principal avec 3 options :
1. **Gestion des Événements** - Ouvre l'interface de gestion des événements
2. **Gestion des Invités** - Ouvre l'interface de gestion des invités
3. **Quitter** - Ferme l'application

### Gestion des Événements
- **Liste** : Affiche tous les événements dans un tableau
- **Ajouter** : Remplissez les champs et cliquez sur "➕ Ajouter"
- **Modifier** : Sélectionnez un événement, modifiez les champs et cliquez sur "✏️ Modifier"
- **Supprimer** : Sélectionnez un événement et cliquez sur "🗑️ Supprimer"
- **Format de date** : dd/MM/yyyy HH:mm (exemple: 25/12/2026 18:00)

### Gestion des Invités
- **Liste** : Affiche tous les invités dans un tableau
- **Filtrer** : Utilisez le ComboBox pour filtrer par statut
- **Ajouter** : Remplissez les champs et cliquez sur "➕ Ajouter"
- **Modifier** : Sélectionnez un invité, modifiez les champs et cliquez sur "✏️ Modifier"
- **Supprimer** : Sélectionnez un invité et cliquez sur "🗑️ Supprimer"
- **Accompagnants** : Utilisez le Spinner pour définir le nombre (0-10)

## Dépendances JavaFX

Le fichier `pom.xml` inclut les dépendances suivantes :
- **javafx-controls** : Composants UI (Button, TextField, TableView, etc.)
- **javafx-fxml** : Chargement des interfaces FXML
- **mysql-connector-j** : Connexion à MySQL

## Dépannage

### Erreur : "Cannot resolve symbol 'javafx'"
- Assurez-vous que Maven a téléchargé les dépendances
- Dans IntelliJ : File > Invalidate Caches > Invalidate and Restart

### Erreur de connexion à la base de données
- Vérifiez que MySQL est démarré
- Vérifiez les paramètres dans `DBConfig.java`
- Assurez-vous que la base de données existe

### L'interface ne s'affiche pas
- Vérifiez que les fichiers FXML sont dans `src/main/resources/fxml/`
- Vérifiez la console pour les erreurs de chargement FXML

## Technologies Utilisées

- **Java 25**
- **JavaFX 21** : Framework d'interface graphique
- **FXML** : Définition déclarative des interfaces
- **MySQL 9.1** : Base de données
- **Maven** : Gestion de dépendances

## Auteur
Projet Wedding Planner - Système de Gestion d'Événements
