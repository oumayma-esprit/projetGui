package ui.controller;

import entite.Evenement;
import entite.TypeEvenement;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import service.EvenementService;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class EvenementController {

    @FXML private TableView<Evenement> tableEvenements;
    @FXML private TableColumn<Evenement, String> colType;
    @FXML private TableColumn<Evenement, String> colLieu;
    @FXML private TableColumn<Evenement, String> colDate;
    @FXML private TableColumn<Evenement, Double> colCout;
    @FXML private TableColumn<Evenement, String> colNotes;

    @FXML private ComboBox<TypeEvenement> cmbType;
    @FXML private TextField txtLieu;
    @FXML private TextField txtDate;
    @FXML private TextField txtCout;
    @FXML private TextArea txtNotes;
    @FXML private Button btnAjouter;
    @FXML private Button btnModifier;
    @FXML private Button btnSupprimer;
    @FXML private Button btnRafraichir;

    private final EvenementService service = new EvenementService();
    private final ObservableList<Evenement> evenements = FXCollections.observableArrayList();
    private Evenement evenementSelectionne = null;

    @FXML
    public void initialize() {
        // Configuration des colonnes
        colType.setCellValueFactory(cellData ->
            new javafx.beans.property.SimpleStringProperty(cellData.getValue().getType().toString()));
        colLieu.setCellValueFactory(new PropertyValueFactory<>("lieu"));
        colDate.setCellValueFactory(cellData -> {
            LocalDateTime date = cellData.getValue().getDate();
            String formatted = date != null ? date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")) : "";
            return new javafx.beans.property.SimpleStringProperty(formatted);
        });
        colCout.setCellValueFactory(new PropertyValueFactory<>("cout"));
        colNotes.setCellValueFactory(new PropertyValueFactory<>("notes"));

        tableEvenements.setItems(evenements);

        // Configuration du ComboBox
        cmbType.setItems(FXCollections.observableArrayList(TypeEvenement.values()));

        // Listener pour la sélection dans la table
        tableEvenements.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldSelection, newSelection) -> {
                if (newSelection != null) {
                    afficherDetailsEvenement(newSelection);
                }
            }
        );

        // Charger les données
        chargerEvenements();
    }

    private void chargerEvenements() {
        try {
            evenements.clear();
            evenements.addAll(service.readAll());
        } catch (SQLException e) {
            afficherErreur("Erreur de chargement", "Impossible de charger les événements: " + e.getMessage());
        }
    }

    private void afficherDetailsEvenement(Evenement evenement) {
        evenementSelectionne = evenement;
        cmbType.setValue(evenement.getType());
        txtLieu.setText(evenement.getLieu());
        if (evenement.getDate() != null) {
            txtDate.setText(evenement.getDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
        }
        txtCout.setText(String.valueOf(evenement.getCout()));
        txtNotes.setText(evenement.getNotes());
    }

    @FXML
    private void handleAjouter() {
        try {
            if (!validerChamps()) {
                return;
            }

            Evenement nouvelEvenement = new Evenement();
            nouvelEvenement.setId(UUID.randomUUID().toString());
            nouvelEvenement.setUserId("USER_DEFAULT");
            nouvelEvenement.setType(cmbType.getValue());
            nouvelEvenement.setLieu(txtLieu.getText());
            nouvelEvenement.setDate(parseDate(txtDate.getText()));
            nouvelEvenement.setCout(Double.parseDouble(txtCout.getText()));
            nouvelEvenement.setNotes(txtNotes.getText());

            if (service.ajouter(nouvelEvenement)) {
                afficherInfo("Succès", "Événement ajouté avec succès !");
                chargerEvenements();
                viderChamps();
            }
        } catch (SQLException e) {
            afficherErreur("Erreur d'ajout", "Impossible d'ajouter l'événement: " + e.getMessage());
        } catch (Exception e) {
            afficherErreur("Erreur", "Erreur: " + e.getMessage());
        }
    }

    @FXML
    private void handleModifier() {
        if (evenementSelectionne == null) {
            afficherAvertissement("Aucune sélection", "Veuillez sélectionner un événement à modifier.");
            return;
        }

        try {
            if (!validerChamps()) {
                return;
            }

            evenementSelectionne.setType(cmbType.getValue());
            evenementSelectionne.setLieu(txtLieu.getText());
            evenementSelectionne.setDate(parseDate(txtDate.getText()));
            evenementSelectionne.setCout(Double.parseDouble(txtCout.getText()));
            evenementSelectionne.setNotes(txtNotes.getText());

            service.modifier(evenementSelectionne);
            afficherInfo("Succès", "Événement modifié avec succès !");
            chargerEvenements();
            viderChamps();
            evenementSelectionne = null;
        } catch (SQLException e) {
            afficherErreur("Erreur de modification", "Impossible de modifier l'événement: " + e.getMessage());
        } catch (Exception e) {
            afficherErreur("Erreur", "Erreur: " + e.getMessage());
        }
    }

    @FXML
    private void handleSupprimer() {
        Evenement selected = tableEvenements.getSelectionModel().getSelectedItem();
        if (selected == null) {
            afficherAvertissement("Aucune sélection", "Veuillez sélectionner un événement à supprimer.");
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation");
        confirmation.setHeaderText("Supprimer l'événement ?");
        confirmation.setContentText("Êtes-vous sûr de vouloir supprimer cet événement ?");

        confirmation.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    if (service.supprimer(selected.getId())) {
                        afficherInfo("Succès", "Événement supprimé avec succès !");
                        chargerEvenements();
                        viderChamps();
                        evenementSelectionne = null;
                    }
                } catch (SQLException e) {
                    afficherErreur("Erreur de suppression", "Impossible de supprimer l'événement: " + e.getMessage());
                }
            }
        });
    }

    @FXML
    private void handleRafraichir() {
        chargerEvenements();
        viderChamps();
        evenementSelectionne = null;
    }

    private boolean validerChamps() {
        if (cmbType.getValue() == null) {
            afficherAvertissement("Champ manquant", "Veuillez sélectionner un type d'événement.");
            return false;
        }
        if (txtLieu.getText().trim().isEmpty()) {
            afficherAvertissement("Champ manquant", "Veuillez entrer un lieu.");
            return false;
        }
        if (txtDate.getText().trim().isEmpty()) {
            afficherAvertissement("Champ manquant", "Veuillez entrer une date (format: dd/MM/yyyy HH:mm).");
            return false;
        }
        if (txtCout.getText().trim().isEmpty()) {
            afficherAvertissement("Champ manquant", "Veuillez entrer un coût.");
            return false;
        }
        try {
            Double.parseDouble(txtCout.getText());
        } catch (NumberFormatException e) {
            afficherAvertissement("Format invalide", "Le coût doit être un nombre.");
            return false;
        }
        return true;
    }

    private LocalDateTime parseDate(String dateStr) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return LocalDateTime.parse(dateStr, formatter);
    }

    private void viderChamps() {
        cmbType.setValue(null);
        txtLieu.clear();
        txtDate.clear();
        txtCout.clear();
        txtNotes.clear();
    }

    private void afficherInfo(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void afficherErreur(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void afficherAvertissement(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
