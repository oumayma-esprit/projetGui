# 🎯 DÉMARRAGE RAPIDE - WEDDING PLANNER JAVAFX

## 📍 Vous êtes ici
```
C:\Users\MSI\Desktop\java_project\wedding_planner1\wedding_planner\
```

## 🚀 Lancement en 3 Étapes

### ✅ ÉTAPE 1 : Ouvrir le projet
**Double-cliquez sur :** `open_with_intellij.bat`

OU manuellement :
1. Ouvrez IntelliJ IDEA
2. File → Open
3. Sélectionnez ce dossier

---

### ✅ ÉTAPE 2 : Attendre Maven
Un message apparaîtra :
```
"Maven projects need to be imported"
```
→ Cliquez sur **"Enable Auto-Import"** ou **"Import Changes"**

Patientez 2-5 minutes pendant le téléchargement de JavaFX...

---

### ✅ ÉTAPE 3 : Lancer l'application
1. Ouvrez : `src/main/java/ui/WeddingPlannerApp.java`
2. Clic droit → **Run 'WeddingPlannerApp.main()'**

---

## 🎨 Ce que vous verrez

### 1️⃣ Menu Principal
```
╔══════════════════════════════════════╗
║                                      ║
║        🎊 Wedding Planner 🎊         ║
║   Système de Gestion d'Événements   ║
║                                      ║
║    ┌──────────────────────────┐     ║
║    │ Gestion des Événements   │     ║
║    │         [BLEU]           │     ║
║    └──────────────────────────┘     ║
║                                      ║
║    ┌──────────────────────────┐     ║
║    │ Gestion des Invités      │     ║
║    │         [VERT]           │     ║
║    └──────────────────────────┘     ║
║                                      ║
║    ┌──────────────────────────┐     ║
║    │ Quitter [ROUGE]          │     ║
║    └──────────────────────────┘     ║
║                                      ║
╚══════════════════════════════════════╝
```

### 2️⃣ Gestion des Événements
Cliquez sur "Gestion des Événements" pour voir :

**GAUCHE : Tableau des événements**
- Type (HENNA, WTIYA, KATB_EN_SDEK, MARIAGE)
- Lieu
- Date (dd/MM/yyyy HH:mm)
- Coût (TND)
- Notes

**DROITE : Formulaire**
- Type : [Dropdown] ▼
- Lieu : [____________________]
- Date : [__/__/____ __:__]
- Coût : [____________________]
- Notes : [____________________]
         [____________________]

- [➕ AJOUTER] [✏️ MODIFIER] [🗑️ SUPPRIMER]

### 3️⃣ Gestion des Invités
Cliquez sur "Gestion des Invités" pour voir :

**GAUCHE : Tableau des invités**
- Nom
- Téléphone
- Email
- Statut (INVITE, CONFIRME, REFUSE)
- Accompagnants
- Notes

**DROITE : Formulaire**
- Nom : [____________________]
- Téléphone : [____________________]
- Email : [____________________]
- Statut : [Dropdown] ▼
- Accompagnants : [⊟ 0 ⊞]
- Notes : [____________________]
         [____________________]

- [🔍 FILTRER] [🔄 RAFRAÎCHIR]
- [➕ AJOUTER] [✏️ MODIFIER] [🗑️ SUPPRIMER]

---

## 📝 Test Rapide

### Test Événement
1. Cliquez "Gestion des Événements"
2. Remplissez :
   - Type : HENNA
   - Lieu : Maison de famille
   - Date : 25/12/2026 18:00
   - Coût : 2500
   - Notes : Cérémonie traditionnelle
3. Cliquez [➕ AJOUTER]
4. ✅ Votre événement apparaît dans le tableau !

### Test Invité
1. Cliquez "Gestion des Invités"
2. Remplissez :
   - Nom : Ahmed Ben Ali
   - Téléphone : 98765432
   - Email : ahmed@example.com
   - Statut : INVITE
   - Accompagnants : 2
   - Notes : Famille proche
3. Cliquez [➕ AJOUTER]
4. ✅ Votre invité apparaît dans le tableau !

---

## ⚠️ Problèmes Fréquents

### ❌ "Cannot resolve symbol 'javafx'"
**Solution :**
1. Clic droit sur `pom.xml`
2. Maven → Reload Project
3. Attendez le téléchargement

### ❌ L'application ne démarre pas
**Solution :**
1. File → Project Structure
2. Project SDK : Choisissez Java 21+
3. Language Level : 21 ou supérieur

### ❌ Erreur de base de données
**Solution :**
1. Démarrez MySQL
2. Vérifiez `src/main/java/utils/DBConfig.java`
3. Assurez-vous que la base de données existe

---

## 📚 Documentation Complète

- **GUIDE_DEMARRAGE.md** → Guide détaillé avec explications
- **README_JAVAFX.md** → Documentation technique
- **INTERFACES_JAVAFX.md** → Résumé de l'implémentation

---

## ✅ Checklist

Avant de lancer :
- [ ] IntelliJ IDEA installé
- [ ] Java JDK 21+ installé
- [ ] Projet ouvert dans IntelliJ
- [ ] Maven a chargé les dépendances
- [ ] MySQL démarré
- [ ] Base de données créée

---

## 🎊 Bon Développement !

Votre application Wedding Planner est prête à l'emploi avec :
- ✅ Interface graphique moderne
- ✅ Gestion complète des Événements
- ✅ Gestion complète des Invités
- ✅ Connexion à la base de données
- ✅ Design professionnel

**Profitez-en !** 🚀

---

## 💡 Astuce Finale

Pour modifier l'apparence :
- Éditez les fichiers `.fxml` dans `src/main/resources/fxml/`
- Changez les couleurs dans les attributs `style=""` des boutons
- Modifiez la logique dans les contrôleurs `ui/controller/`

Amusez-vous bien ! 🎉
