package ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class WeddingPlannerApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        try {
            // Charger l'écran de connexion
            Parent root = FXMLLoader.load(getClass().getResource("/fxml/LoginView.fxml"));

            // ⭐ TAILLE FIXE: 550x400 (compacte et présentable)
            Scene scene = new Scene(root, 420, 500);

            // Configuration de la fenêtre de connexion
            primaryStage.setTitle("Wedding Planner - Connexion");
            primaryStage.setScene(scene);
            primaryStage.setResizable(false); // ⭐ NON REDIMENSIONNABLE
            primaryStage.centerOnScreen();

            // Afficher la fenêtre
            primaryStage.show();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
