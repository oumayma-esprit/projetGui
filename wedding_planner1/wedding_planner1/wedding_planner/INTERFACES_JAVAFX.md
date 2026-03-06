# 🎉 Wedding Planner - Interfaces JavaFX Créées

## ✅ Résumé de l'Implémentation

J'ai créé avec succès des interfaces graphiques JavaFX pour votre projet Wedding Planner, spécifiquement pour les **Événements** et les **Invités** comme demandé.

---

## 📁 Fichiers Créés

### 1. Application Principale
- **`ui/WeddingPlannerApp.java`** - Point d'entrée de l'application JavaFX
  - Lance l'interface graphique
  - Charge le menu principal

### 2. Contrôleurs (Logique Métier)
- **`ui/controller/MainMenuController.java`** - Menu principal avec 3 boutons
- **`ui/controller/EvenementController.java`** - Gestion complète des événements
- **`ui/controller/InviteController.java`** - Gestion complète des invités

### 3. Interfaces FXML (Design)
- **`resources/fxml/MainMenu.fxml`** - Interface du menu principal
- **`resources/fxml/EvenementView.fxml`** - Interface de gestion des événements
- **`resources/fxml/InviteView.fxml`** - Interface de gestion des invités

### 4. Configuration
- **`pom.xml`** (modifié) - Ajout des dépendances JavaFX
- **`module-info.java`** - Configuration des modules JavaFX
- **`README_JAVAFX.md`** - Documentation complète
- **`GUIDE_DEMARRAGE.md`** - Guide de démarrage rapide
- **`run_app.ps1`** - Script PowerShell pour lancer l'application

---

## 🎨 Aperçu des Interfaces

### Menu Principal
```
┌─────────────────────────────────────┐
│        Wedding Planner              │
│  Système de Gestion d'Événements    │
│                                     │
│  ┌───────────────────────────────┐ │
│  │  Gestion des Événements  🎊  │ │
│  └───────────────────────────────┘ │
│                                     │
│  ┌───────────────────────────────┐ │
│  │  Gestion des Invités     👥  │ │
│  └───────────────────────────────┘ │
│                                     │
│  ┌───────────────────────────────┐ │
│  │  Quitter                 ❌  │ │
│  └───────────────────────────────┘ │
└─────────────────────────────────────┘
```

### Interface Événements
```
┌────────────────────────────────────────────────────────────────┐
│  📅 Gestion des Événements                                     │
├────────────────────────────────────────────────────────────────┤
│                                                                │
│  Liste des Événements           │  Détails de l'Événement    │
│  ┌───────────────────────┐      │  ┌──────────────────────┐ │
│  │ Type │ Lieu │ Date ... │      │  │ Type: [ComboBox]     │ │
│  ├──────┼──────┼──────────┤      │  │ Lieu: [TextField]    │ │
│  │HENNA │Tunis │25/12/...│      │  │ Date: [TextField]    │ │
│  │      │      │          │      │  │ Coût: [TextField]    │ │
│  │      │      │          │      │  │ Notes: [TextArea]    │ │
│  └───────────────────────┘      │  │                      │ │
│                                  │  │ [➕ Ajouter]        │ │
│                                  │  │ [✏️ Modifier]       │ │
│                                  │  │ [🗑️ Supprimer]     │ │
│                                  │  └──────────────────────┘ │
└────────────────────────────────────────────────────────────────┘
```

### Interface Invités
```
┌────────────────────────────────────────────────────────────────┐
│  👥 Gestion des Invités                                        │
├────────────────────────────────────────────────────────────────┤
│                                                                │
│  Liste des Invités              │  Détails de l'Invité       │
│  🔍 [Filtrer]  🔄 [Rafraîchir] │  ┌──────────────────────┐ │
│  ┌──────────────────────────┐   │  │ Nom: [TextField]     │ │
│  │ Nom │ Tel │ Statut │ ... │   │  │ Tél: [TextField]     │ │
│  ├─────┼─────┼────────┼─────┤   │  │ Email: [TextField]   │ │
│  │Ahmed│98..│CONFIRME│  2  │   │  │ Statut: [ComboBox]   │ │
│  │     │     │        │     │   │  │ Accomp: [Spinner]    │ │
│  │     │     │        │     │   │  │ Notes: [TextArea]    │ │
│  └──────────────────────────┘   │  │                      │ │
│                                  │  │ [➕ Ajouter]        │ │
│                                  │  │ [✏️ Modifier]       │ │
│                                  │  │ [🗑️ Supprimer]     │ │
│                                  │  └──────────────────────┘ │
└────────────────────────────────────────────────────────────────┘
```

---

## 🎯 Fonctionnalités Implémentées

### ✨ Événements
- ✅ Affichage en TableView avec colonnes : Type, Lieu, Date, Coût, Notes
- ✅ Ajout d'événements avec validation
- ✅ Modification d'événements existants
- ✅ Suppression avec confirmation
- ✅ ComboBox pour sélectionner le type (HENNA, WTIYA, KATB_EN_SDEK, MARIAGE)
- ✅ Format de date : dd/MM/yyyy HH:mm
- ✅ Rafraîchissement de la liste
- ✅ Messages d'erreur/succès/avertissement

### ✨ Invités
- ✅ Affichage en TableView avec colonnes : Nom, Téléphone, Email, Statut, Accompagnants, Notes
- ✅ Ajout d'invités avec validation
- ✅ Modification d'invités existants
- ✅ Suppression avec confirmation
- ✅ ComboBox pour le statut (INVITE, CONFIRME, REFUSE)
- ✅ Spinner pour le nombre d'accompagnants (0-10)
- ✅ Filtrage par statut
- ✅ Rafraîchissement de la liste
- ✅ Messages d'erreur/succès/avertissement

---

## 🚀 Comment Lancer l'Application

### Option 1 : IntelliJ IDEA (RECOMMANDÉ)
1. Ouvrez le projet dans IntelliJ
2. Attendez que Maven charge les dépendances JavaFX
3. Lancez `ui.WeddingPlannerApp`

### Option 2 : Maven (si installé)
```bash
cd C:\Users\MSI\Desktop\java_project\wedding_planner1\wedding_planner
mvn javafx:run
```

### Option 3 : Script PowerShell
```powershell
cd C:\Users\MSI\Desktop\java_project\wedding_planner1\wedding_planner
.\run_app.ps1
```

---

## 📚 Documentation

Consultez les fichiers suivants pour plus d'informations :
- **`README_JAVAFX.md`** - Documentation technique complète
- **`GUIDE_DEMARRAGE.md`** - Guide de démarrage rapide avec captures
- **`run_app.ps1`** - Script de lancement automatique

---

## 🎨 Design & UX

### Palette de Couleurs
- **Bleu (#3498db)** : Événements, boutons principaux
- **Vert (#2ecc71)** : Invités, bouton Ajouter
- **Orange (#f39c12)** : Bouton Modifier
- **Rouge (#e74c3c)** : Bouton Supprimer
- **Gris (#95a5a6)** : Bouton Rafraîchir

### Icônes
- ➕ Ajouter
- ✏️ Modifier
- 🗑️ Supprimer
- 🔄 Rafraîchir
- 🔍 Filtrer

---

## ⚙️ Architecture Technique

### Pattern MVC
- **Model** : Classes dans `entite/` (Evenement, Invite, etc.)
- **View** : Fichiers FXML dans `resources/fxml/`
- **Controller** : Classes dans `ui/controller/`

### Services
- **EvenementService** : Logique métier pour les événements
- **InviteService** : Logique métier pour les invités
- Connexion à la base de données MySQL via DAO

---

## ✅ Tests Recommandés

1. **Menu Principal**
   - ✓ Cliquer sur "Gestion des Événements"
   - ✓ Cliquer sur "Gestion des Invités"
   - ✓ Cliquer sur "Quitter"

2. **Événements**
   - ✓ Ajouter un événement
   - ✓ Modifier un événement
   - ✓ Supprimer un événement
   - ✓ Validation des champs obligatoires

3. **Invités**
   - ✓ Ajouter un invité
   - ✓ Modifier un invité
   - ✓ Supprimer un invité
   - ✓ Filtrer par statut
   - ✓ Validation des champs obligatoires

---

## 🎉 Résultat Final

Vous avez maintenant une application JavaFX complète avec :
- ✅ Interface graphique moderne et intuitive
- ✅ Gestion CRUD complète pour Événements
- ✅ Gestion CRUD complète pour Invités
- ✅ Validation des données
- ✅ Messages utilisateur (succès, erreur, confirmation)
- ✅ Filtrage et recherche
- ✅ Design professionnel avec couleurs et icônes

**L'application est prête à être compilée et lancée !** 🚀

---

## 📞 Support

En cas de problème, consultez :
1. **GUIDE_DEMARRAGE.md** - Section "En cas de Problème"
2. **README_JAVAFX.md** - Section "Dépannage"

Bon développement ! 🎊
