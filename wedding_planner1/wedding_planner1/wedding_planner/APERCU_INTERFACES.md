# 🖼️ Aperçu des Interfaces JavaFX

## 📱 Structure de Navigation

```
┌─────────────────────────────────────────────┐
│         MENU PRINCIPAL                      │
│         (MainMenu.fxml)                     │
│                                             │
│   ╔═══════════════════════════════════╗   │
│   ║   🎊 Wedding Planner 🎊           ║   │
│   ║                                   ║   │
│   ║   [1] Gestion des Événements      ║───┼───> Interface Événements
│   ║   [2] Gestion des Invités         ║───┼───> Interface Invités
│   ║   [3] Quitter                     ║   │
│   ╚═══════════════════════════════════╝   │
└─────────────────────────────────────────────┘
```

---

## 1️⃣ Interface Gestion des Événements

### Disposition (SplitPane 60/40)

```
╔════════════════════════════════════════════════════════════════════╗
║  📅 Gestion des Événements                                         ║
╠════════════════════════════════════════════════════════════════════╣
║                                                                    ║
║  ZONE GAUCHE (60%)              │  ZONE DROITE (40%)              ║
║  ═════════════════              │  ══════════════════              ║
║                                 │                                  ║
║  [🔄 Rafraîchir]               │  Détails de l'Événement          ║
║                                 │  ───────────────────────         ║
║  ┌─────────────────────────┐   │                                  ║
║  │ Type    │Lieu  │Date ... │   │  Type d'Événement *              ║
║  ├─────────┼──────┼─────────┤   │  [HENNA          ▼]             ║
║  │ HENNA   │Tunis │25/12/..│   │                                  ║
║  │ WTIYA   │Sousse│15/01/..│   │  Lieu *                          ║
║  │ MARIAGE │Sfax  │20/02/..│   │  [_____________________]         ║
║  │         │      │         │   │                                  ║
║  │         │      │         │   │  Date et Heure *                 ║
║  │         │      │         │   │  [dd/MM/yyyy HH:mm____]         ║
║  │ [Cliquer pour sélectionner] │  Format: 25/12/2026 18:00       ║
║  └─────────────────────────┘   │                                  ║
║                                 │  Coût (TND) *                    ║
║                                 │  [_____________________]         ║
║                                 │                                  ║
║                                 │  Notes                           ║
║                                 │  [_____________________ ]        ║
║                                 │  [_____________________ ]        ║
║                                 │  [_____________________ ]        ║
║                                 │                                  ║
║                                 │  ┌─────────────────────┐        ║
║                                 │  │  ➕ Ajouter         │        ║
║                                 │  └─────────────────────┘        ║
║                                 │  ┌─────────────────────┐        ║
║                                 │  │  ✏️ Modifier        │        ║
║                                 │  └─────────────────────┘        ║
║                                 │  ┌─────────────────────┐        ║
║                                 │  │  🗑️ Supprimer      │        ║
║                                 │  └─────────────────────┘        ║
║                                 │                                  ║
║                                 │  * Champs obligatoires           ║
╚════════════════════════════════════════════════════════════════════╝
```

### Colonnes du Tableau
| Colonne | Largeur | Description |
|---------|---------|-------------|
| Type | 120px | HENNA, WTIYA, KATB_EN_SDEK, MARIAGE |
| Lieu | 150px | Lieu de l'événement |
| Date | 130px | Format: dd/MM/yyyy HH:mm |
| Coût (TND) | 100px | Prix en dinars tunisiens |
| Notes | 180px | Informations supplémentaires |

### Actions Disponibles
- **➕ Ajouter** : Valide les champs et crée un nouvel événement
- **✏️ Modifier** : Met à jour l'événement sélectionné
- **🗑️ Supprimer** : Supprime avec confirmation
- **🔄 Rafraîchir** : Recharge la liste depuis la base de données

---

## 2️⃣ Interface Gestion des Invités

### Disposition (SplitPane 60/40)

```
╔════════════════════════════════════════════════════════════════════╗
║  👥 Gestion des Invités                                            ║
╠════════════════════════════════════════════════════════════════════╣
║                                                                    ║
║  ZONE GAUCHE (60%)              │  ZONE DROITE (40%)              ║
║  ═════════════════              │  ══════════════════              ║
║                                 │                                  ║
║  [Filtrer: INVITE   ▼] [🔍] [🔄]│  Détails de l'Invité           ║
║                                 │  ────────────────────            ║
║  ┌─────────────────────────┐   │                                  ║
║  │Nom   │Tel  │Email│Stat..│   │  Nom complet *                   ║
║  ├──────┼─────┼─────┼──────┤   │  [_____________________]         ║
║  │Ahmed │987..│@... │CONF  │   │                                  ║
║  │Fatma │555..│@... │INVITE│   │  Téléphone *                     ║
║  │Karim │999..│@... │REFUSE│   │  [_____________________]         ║
║  │      │     │     │      │   │                                  ║
║  │      │     │     │      │   │  Email                           ║
║  │ [Cliquer pour sélectionner] │  [_____________________]         ║
║  └─────────────────────────┘   │                                  ║
║                                 │  Statut *                        ║
║                                 │  [CONFIRME       ▼]             ║
║                                 │                                  ║
║                                 │  Nombre d'Accompagnants          ║
║                                 │  [  ⊟  ]  2  [  ⊞  ]            ║
║                                 │                                  ║
║                                 │  Notes                           ║
║                                 │  [_____________________ ]        ║
║                                 │  [_____________________ ]        ║
║                                 │  [_____________________ ]        ║
║                                 │                                  ║
║                                 │  ┌─────────────────────┐        ║
║                                 │  │  ➕ Ajouter         │        ║
║                                 │  └─────────────────────┘        ║
║                                 │  ┌─────────────────────┐        ║
║                                 │  │  ✏️ Modifier        │        ║
║                                 │  └─────────────────────┘        ║
║                                 │  ┌─────────────────────┐        ║
║                                 │  │  🗑️ Supprimer      │        ║
║                                 │  └─────────────────────┘        ║
║                                 │                                  ║
║                                 │  * Champs obligatoires           ║
╚════════════════════════════════════════════════════════════════════╝
```

### Colonnes du Tableau
| Colonne | Largeur | Description |
|---------|---------|-------------|
| Nom | 150px | Nom complet de l'invité |
| Téléphone | 100px | Numéro de téléphone |
| Email | 150px | Adresse email |
| Statut | 100px | INVITE, CONFIRME, REFUSE |
| Accompagnants | 100px | Nombre (0-10) |
| Notes | 150px | Informations supplémentaires |

### Actions Disponibles
- **➕ Ajouter** : Crée un nouvel invité
- **✏️ Modifier** : Met à jour l'invité sélectionné
- **🗑️ Supprimer** : Supprime avec confirmation
- **🔍 Filtrer** : Filtre par statut (INVITE, CONFIRME, REFUSE)
- **🔄 Rafraîchir** : Recharge la liste complète

---

## 🎨 Palette de Couleurs

### Couleurs Principales
```css
/* Menu Principal */
background: #3498db (Bleu)
hover: #2980b9

/* Gestion Événements */
header: #3498db (Bleu)
bouton-ajouter: #2ecc71 (Vert)
bouton-modifier: #f39c12 (Orange)
bouton-supprimer: #e74c3c (Rouge)
bouton-rafraichir: #95a5a6 (Gris)

/* Gestion Invités */
header: #2ecc71 (Vert)
bouton-ajouter: #2ecc71 (Vert)
bouton-modifier: #f39c12 (Orange)
bouton-supprimer: #e74c3c (Rouge)
bouton-filtrer: #9b59b6 (Violet)
bouton-rafraichir: #95a5a6 (Gris)
```

---

## 📋 Scénarios d'Utilisation

### Scénario 1 : Ajouter un Événement
1. Cliquer sur "Gestion des Événements" dans le menu
2. Sélectionner le type dans le ComboBox
3. Remplir lieu, date (dd/MM/yyyy HH:mm), coût
4. Ajouter des notes (optionnel)
5. Cliquer sur "➕ Ajouter"
6. Message de succès affiché
7. L'événement apparaît dans le tableau

### Scénario 2 : Modifier un Invité
1. Cliquer sur "Gestion des Invités" dans le menu
2. Cliquer sur un invité dans le tableau
3. Ses détails s'affichent dans le formulaire
4. Modifier les champs souhaités
5. Cliquer sur "✏️ Modifier"
6. Message de succès affiché
7. Le tableau se met à jour automatiquement

### Scénario 3 : Filtrer les Invités
1. Dans l'interface des invités
2. Sélectionner un statut dans le ComboBox de filtrage
3. Cliquer sur "🔍 Filtrer"
4. Seuls les invités avec ce statut sont affichés
5. Cliquer sur "🔄 Rafraîchir" pour voir tous les invités

### Scénario 4 : Supprimer un Événement
1. Sélectionner un événement dans le tableau
2. Cliquer sur "🗑️ Supprimer"
3. Une boîte de confirmation apparaît
4. Cliquer sur "OK" pour confirmer
5. Message de succès affiché
6. L'événement disparaît du tableau

---

## 🎯 Validation des Données

### Événements
✅ **Champs obligatoires :**
- Type (ComboBox)
- Lieu (TextField)
- Date (TextField au format dd/MM/yyyy HH:mm)
- Coût (TextField numérique)

❌ **Messages d'erreur :**
- "Veuillez sélectionner un type d'événement"
- "Veuillez entrer un lieu"
- "Veuillez entrer une date (format: dd/MM/yyyy HH:mm)"
- "Le coût doit être un nombre"

### Invités
✅ **Champs obligatoires :**
- Nom (TextField)
- Téléphone (TextField)
- Statut (ComboBox)

❌ **Messages d'erreur :**
- "Veuillez entrer un nom"
- "Veuillez entrer un téléphone"
- "Veuillez sélectionner un statut"

---

## 🔔 Messages Utilisateur

### Types de Messages
```
┌─────────────────────────────────┐
│ ℹ️ Information                  │
│ Événement ajouté avec succès !  │
│              [OK]               │
└─────────────────────────────────┘

┌─────────────────────────────────┐
│ ⚠️ Avertissement               │
│ Veuillez sélectionner un statut │
│              [OK]               │
└─────────────────────────────────┘

┌─────────────────────────────────┐
│ ❌ Erreur                       │
│ Impossible de charger les       │
│ événements: Connection refused  │
│              [OK]               │
└─────────────────────────────────┘

┌─────────────────────────────────┐
│ ❓ Confirmation                 │
│ Êtes-vous sûr de vouloir        │
│ supprimer cet événement ?       │
│       [Annuler]  [OK]           │
└─────────────────────────────────┘
```

---

## 🚀 Résumé Technique

### Technologies
- **JavaFX 21** : Framework UI
- **FXML** : Définition déclarative des interfaces
- **CSS inline** : Stylisation des boutons
- **PropertyValueFactory** : Binding des données au TableView
- **ObservableList** : Liste réactive pour le TableView

### Architecture MVC
- **Model** : Classes dans `entite/`
- **View** : Fichiers FXML dans `resources/fxml/`
- **Controller** : Classes dans `ui/controller/`

### Composants JavaFX Utilisés
- `TableView` & `TableColumn` : Affichage des données
- `ComboBox` : Sélection Type & Statut
- `TextField` : Saisie texte
- `TextArea` : Notes multilignes
- `Spinner` : Nombre d'accompagnants
- `Button` : Actions CRUD
- `SplitPane` : Division gauche/droite
- `BorderPane` : Layout principal
- `VBox` & `HBox` : Layout vertical/horizontal

---

## ✅ Checklist de Test

### Tests Fonctionnels
- [ ] Menu principal s'affiche correctement
- [ ] Boutons du menu ouvrent les bonnes fenêtres
- [ ] Tableau des événements charge les données
- [ ] Ajout d'événement fonctionne
- [ ] Modification d'événement fonctionne
- [ ] Suppression d'événement avec confirmation
- [ ] Tableau des invités charge les données
- [ ] Ajout d'invité fonctionne
- [ ] Modification d'invité fonctionne
- [ ] Suppression d'invité avec confirmation
- [ ] Filtrage par statut fonctionne
- [ ] Rafraîchissement des listes
- [ ] Validation des champs obligatoires
- [ ] Messages d'erreur/succès affichés

### Tests Visuels
- [ ] Couleurs correctes (bleu, vert, orange, rouge)
- [ ] Icônes emoji affichées
- [ ] Texte lisible et bien aligné
- [ ] Boutons ont la bonne taille
- [ ] SplitPane peut être redimensionné
- [ ] Responsive design fonctionne

---

🎉 **Votre application Wedding Planner est complète et prête à l'emploi !**
 of 