package ui.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    @FXML
    public void initialize() {
        if (usernameField != null) {
            javafx.application.Platform.runLater(() -> usernameField.requestFocus());
        }
    }

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            showError("Veuillez remplir tous les champs");
            return;
        }

        UserInfo userInfo = authenticateAndGetUserInfo(username, password);

        if (userInfo != null) {
            try {
                // Obtenir la fenêtre actuelle de login
                Stage currentStage = (Stage) usernameField.getScene().getWindow();

                // Charger le menu principal
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/MainMenu.fxml"));
                Parent root = loader.load();

                MainMenuController mainController = loader.getController();
                mainController.setCurrentUser(userInfo.firstName, userInfo.lastName);

                // TAILLE FIXE POUR LE MENU: 1200x800 (toujours la même)
                Scene menuScene = new Scene(root, 1200, 800);

                // RÉINITIALISER TOUTES LES PROPRIÉTÉS DE LA FENÊTRE
                currentStage.setTitle("Wedding Planner - Menu Principal");
                currentStage.setScene(menuScene);

                // IMPORTANT: Rendre non redimensionnable AVANT de définir la taille
                currentStage.setResizable(false);

                // Désactiver tous les modes spéciaux
                currentStage.setMaximized(false);
                currentStage.setFullScreen(false);
                currentStage.setIconified(false);

                // FORCER LA TAILLE EXACTE
                currentStage.setWidth(1200);
                currentStage.setHeight(800);

                // ENLEVER TOUTES LES CONTRAINTES DE TAILLE
                currentStage.setMinWidth(1200);
                currentStage.setMinHeight(800);
                currentStage.setMaxWidth(1200);
                currentStage.setMaxHeight(800);

                // Centrer la fenêtre
                currentStage.centerOnScreen();

            } catch (Exception e) {
                e.printStackTrace();
                showError("Erreur lors de l'ouverture du menu principal");
            }
        } else {
            showError("Nom d'utilisateur ou mot de passe incorrect");
        }
    }

    private UserInfo authenticateAndGetUserInfo(String username, String password) {
        // VERSION TEST: Mot de passe = "1234"
        if (password.equals("1234")) {
            UserInfo userInfo = new UserInfo();
            userInfo.username = username;

            // SIMPLE : Utiliser le username comme prénom
            userInfo.firstName = username;
            userInfo.lastName = ""; // Pas de nom de famille

            return userInfo;
        }
        return null;
    }

    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);

        new Thread(() -> {
            try {
                Thread.sleep(3000);
                javafx.application.Platform.runLater(() -> errorLabel.setVisible(false));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    private static class UserInfo {
        String username;
        String firstName;
        String lastName;
        String email;
    }
}