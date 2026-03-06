package ui.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.stage.Screen;

public class MainMenuController {

    @FXML
    private Label welcomeLabel;

    @FXML
    private Label evenementsCountLabel;

    @FXML
    private Label dinersCountLabel;

    @FXML
    private Label prestatairesCountLabel;

    @FXML
    private Label invitesCountLabel;

    private String currentFirstName = "";
    private String currentLastName = "";

    @FXML
    public void initialize() {
        updateWelcomeMessage();
        updateCounts();
    }

    public void setCurrentUser(String firstName, String lastName) {
        this.currentFirstName = firstName != null ? firstName : "";
        this.currentLastName = lastName != null ? lastName : "";
        updateWelcomeMessage();
    }

    private void updateWelcomeMessage() {
        if (welcomeLabel != null) {
            String displayName = "";

            if (!currentFirstName.isEmpty()) {
                displayName = currentFirstName;
                if (!currentLastName.isEmpty()) {
                    displayName += " " + currentLastName;
                }
            } else if (!currentLastName.isEmpty()) {
                displayName = currentLastName;
            } else {
                displayName = "Utilisateur";
            }

            welcomeLabel.setText("Bienvenue, " + displayName + " 👋");
        }
    }

    private void updateCounts() {
        // TODO: Implémenter avec vos services/DAO
    }

    private void updateCountLabel(Label label, int count) {
        if (label != null) {
            String plural = count > 1 ? "s" : "";
            label.setText(count + " élément" + plural + " ajouté" + plural);
        }
    }

    @FXML
    private void handleGestionEvenements() throws Exception {
        loadNewSceneMaximized("/fxml/EvenementView.fxml", "Gestion des Événements", 1000, 700);
    }

    @FXML
    private void handleGestionInvites() throws Exception {
        loadNewSceneMaximized("/fxml/InviteView.fxml", "Gestion des Invités", 1000, 700);
    }

    @FXML
    private void handleGestionPrestataires() throws Exception {
        loadNewSceneMaximized("/fxml/PrestataireView.fxml", "Gestion des Prestataires", 1100, 700);
    }

    @FXML
    private void handleGestionDiners() throws Exception {
        loadNewSceneMaximized("/fxml/DinerView.fxml", "Gestion des Diners", 1580, 750);
    }

    @FXML
    private void handleBudget() throws Exception {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Budget");
        alert.setHeaderText("Fonctionnalité Budget");
        alert.setContentText("La vue Budget sera bientôt disponible.");
        alert.showAndWait();
    }

    @FXML
    private void handleDeconnexion() {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Déconnexion");
        alert.setHeaderText("Confirmer la déconnexion");
        alert.setContentText("Êtes-vous sûr de vouloir vous déconnecter ?");

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    // Charger la vue de connexion
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/LoginView.fxml"));
                    Parent loginRoot = loader.load();

                    // Obtenir la fenêtre actuelle
                    Stage currentStage = (Stage) welcomeLabel.getScene().getWindow();

                    // Créer une nouvelle scène de login
                    Scene loginScene = new Scene(loginRoot, 420, 500);

                    // RÉINITIALISER COMPLÈTEMENT LA FENÊTRE
                    currentStage.setTitle("Wedding Planner - Connexion");
                    currentStage.setScene(loginScene);

                    // IMPORTANT: Désactiver redimensionnement AVANT de définir la taille
                    currentStage.setResizable(false);

                    // Désactiver tous les modes spéciaux
                    currentStage.setMaximized(false);
                    currentStage.setFullScreen(false);
                    currentStage.setIconified(false);

                    // FORCER LA TAILLE EXACTE DU LOGIN
                    currentStage.setWidth(420);
                    currentStage.setHeight(500);

                    // DÉFINIR DES CONTRAINTES FIXES POUR LE LOGIN
                    currentStage.setMinWidth(420);
                    currentStage.setMinHeight(500);
                    currentStage.setMaxWidth(420);
                    currentStage.setMaxHeight(500);

                    // Recentrer la fenêtre
                    currentStage.centerOnScreen();

                } catch (Exception e) {
                    e.printStackTrace();
                    System.exit(0);
                }
            }
        });
    }

    @FXML
    private void handleQuitter() {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Quitter");
        alert.setHeaderText("Confirmer la sortie");
        alert.setContentText("Êtes-vous sûr de vouloir quitter l'application ?");

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                System.exit(0);
            }
        });
    }

    /**
     * Méthode pour charger une nouvelle scène maximisée
     */
    private void loadNewSceneMaximized(String fxmlPath, String title, int preferredWidth, int preferredHeight) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
        Parent root = loader.load();

        Stage currentStage = (Stage) welcomeLabel.getScene().getWindow();

        // Calculer une taille raisonnable basée sur l'écran
        Screen screen = Screen.getPrimary();
        double screenWidth = screen.getBounds().getWidth();
        double screenHeight = screen.getBounds().getHeight();

        // Prendre 90% de l'écran ou la taille préférée, selon ce qui est plus petit
        double width = Math.min(preferredWidth, screenWidth * 0.9);
        double height = Math.min(preferredHeight, screenHeight * 0.9);

        Scene newScene = new Scene(root, width, height);

        currentStage.setTitle(title);
        currentStage.setScene(newScene);

        // RÉINITIALISER LES PROPRIÉTÉS POUR LES VUES DE GESTION
        currentStage.setResizable(true);

        // Enlever les contraintes fixes
        currentStage.setMinWidth(800);
        currentStage.setMinHeight(600);
        currentStage.setMaxWidth(Double.MAX_VALUE);
        currentStage.setMaxHeight(Double.MAX_VALUE);

        // Maximiser la fenêtre
        currentStage.setMaximized(true);

        // Désactiver le plein écran
        currentStage.setFullScreen(false);
    }
}