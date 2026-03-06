package ui.controller;

import entite.Prestataire;
import entite.TypePrestataire;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import service.PrestataireService;

import java.sql.SQLException;
import java.util.UUID;

public class PrestataireController {

    @FXML private TableView<Prestataire> tablePrestataires;
    @FXML private TableColumn<Prestataire, String> colType;
    @FXML private TableColumn<Prestataire, String> colNom;
    @FXML private TableColumn<Prestataire, String> colTelephone;
    @FXML private TableColumn<Prestataire, String> colEmail;
    @FXML private TableColumn<Prestataire, String> colAdresse;
    @FXML private TableColumn<Prestataire, Double> colPrix;
    @FXML private TableColumn<Prestataire, String> colNotes;

    @FXML private ComboBox<TypePrestataire> cmbType;
    @FXML private TextField txtNom;
    @FXML private TextField txtTelephone;
    @FXML private TextField txtEmail;
    @FXML private TextField txtAdresse;
    @FXML private TextField txtPrix;
    @FXML private TextArea txtNotes;
    @FXML private Button btnAjouter;
    @FXML private Button btnModifier;
    @FXML private Button btnSupprimer;
    @FXML private Button btnRafraichir;
    @FXML private ComboBox<TypePrestataire> cmbFiltreType;
    @FXML private Button btnFiltrer;

    private final PrestataireService service = new PrestataireService();
    private final ObservableList<Prestataire> prestataires = FXCollections.observableArrayList();
    private Prestataire prestataireSelectionne = null;

    @FXML
    public void initialize() {
        // Configuration des colonnes
        colType.setCellValueFactory(cellData ->
            new javafx.beans.property.SimpleStringProperty(cellData.getValue().getType().toString()));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colTelephone.setCellValueFactory(new PropertyValueFactory<>("telephone"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colAdresse.setCellValueFactory(new PropertyValueFactory<>("adresse"));
        colPrix.setCellValueFactory(new PropertyValueFactory<>("prix"));
        colNotes.setCellValueFactory(new PropertyValueFactory<>("notes"));

        tablePrestataires.setItems(prestataires);

        // Configuration des ComboBox
        cmbType.setItems(FXCollections.observableArrayList(TypePrestataire.values()));
        cmbFiltreType.setItems(FXCollections.observableArrayList(TypePrestataire.values()));

        // Listener pour la sélection dans la table
        tablePrestataires.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldSelection, newSelection) -> {
                if (newSelection != null) {
                    afficherDetailsPrestataire(newSelection);
                }
            }
        );

        // Charger les données
        chargerPrestataires();
    }

    private void chargerPrestataires() {
        try {
            prestataires.clear();
            prestataires.addAll(service.readAll());
        } catch (SQLException e) {
            afficherErreur("Erreur de chargement", "Impossible de charger les prestataires: " + e.getMessage());
        }
    }

    private void afficherDetailsPrestataire(Prestataire prestataire) {
        prestataireSelectionne = prestataire;
        cmbType.setValue(prestataire.getType());
        txtNom.setText(prestataire.getNom());
        txtTelephone.setText(prestataire.getTelephone());
        txtEmail.setText(prestataire.getEmail());
        txtAdresse.setText(prestataire.getAdresse());
        txtPrix.setText(String.valueOf(prestataire.getPrix()));
        txtNotes.setText(prestataire.getNotes());
    }

    @FXML
    private void handleAjouter() {
        try {
            if (!validerChamps()) {
                return;
            }

            Prestataire nouveauPrestataire = new Prestataire();
            nouveauPrestataire.setId(UUID.randomUUID().toString());
            nouveauPrestataire.setUserId("USER_DEFAULT");
            nouveauPrestataire.setType(cmbType.getValue());
            nouveauPrestataire.setNom(txtNom.getText());
            nouveauPrestataire.setTelephone(txtTelephone.getText());
            nouveauPrestataire.setEmail(txtEmail.getText());
            nouveauPrestataire.setAdresse(txtAdresse.getText());
            nouveauPrestataire.setPrix(Double.parseDouble(txtPrix.getText()));
            nouveauPrestataire.setNotes(txtNotes.getText());

            if (service.ajouter(nouveauPrestataire)) {
                afficherInfo("Succès", "Prestataire ajouté avec succès !");
                chargerPrestataires();
                viderChamps();
            }
        } catch (SQLException e) {
            afficherErreur("Erreur d'ajout", "Impossible d'ajouter le prestataire: " + e.getMessage());
        } catch (NumberFormatException e) {
            afficherErreur("Erreur", "Le prix doit être un nombre valide.");
        }
    }

    @FXML
    private void handleModifier() {
        if (prestataireSelectionne == null) {
            afficherAvertissement("Aucune sélection", "Veuillez sélectionner un prestataire à modifier.");
            return;
        }

        try {
            if (!validerChamps()) {
                return;
            }

            prestataireSelectionne.setType(cmbType.getValue());
            prestataireSelectionne.setNom(txtNom.getText());
            prestataireSelectionne.setTelephone(txtTelephone.getText());
            prestataireSelectionne.setEmail(txtEmail.getText());
            prestataireSelectionne.setAdresse(txtAdresse.getText());
            prestataireSelectionne.setPrix(Double.parseDouble(txtPrix.getText()));
            prestataireSelectionne.setNotes(txtNotes.getText());

            service.modifier(prestataireSelectionne);
            afficherInfo("Succès", "Prestataire modifié avec succès !");
            chargerPrestataires();
            viderChamps();
            prestataireSelectionne = null;
        } catch (SQLException e) {
            afficherErreur("Erreur de modification", "Impossible de modifier le prestataire: " + e.getMessage());
        } catch (NumberFormatException e) {
            afficherErreur("Erreur", "Le prix doit être un nombre valide.");
        }
    }

    @FXML
    private void handleSupprimer() {
        Prestataire selected = tablePrestataires.getSelectionModel().getSelectedItem();
        if (selected == null) {
            afficherAvertissement("Aucune sélection", "Veuillez sélectionner un prestataire à supprimer.");
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation");
        confirmation.setHeaderText("Supprimer le prestataire ?");
        confirmation.setContentText("Êtes-vous sûr de vouloir supprimer ce prestataire ?");

        confirmation.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    if (service.supprimer(selected.getId())) {
                        afficherInfo("Succès", "Prestataire supprimé avec succès !");
                        chargerPrestataires();
                        viderChamps();
                        prestataireSelectionne = null;
                    }
                } catch (SQLException e) {
                    afficherErreur("Erreur de suppression", "Impossible de supprimer le prestataire: " + e.getMessage());
                }
            }
        });
    }

    @FXML
    private void handleRafraichir() {
        chargerPrestataires();
        viderChamps();
        prestataireSelectionne = null;
        cmbFiltreType.setValue(null);
    }

    @FXML
    private void handleFiltrer() {
        if (cmbFiltreType.getValue() == null) {
            chargerPrestataires();
            return;
        }

        try {
            prestataires.clear();
            prestataires.addAll(service.filtrerParType(cmbFiltreType.getValue()));
        } catch (SQLException e) {
            afficherErreur("Erreur de filtrage", "Impossible de filtrer les prestataires: " + e.getMessage());
        }
    }

    private boolean validerChamps() {
        if (cmbType.getValue() == null) {
            afficherAvertissement("Champ manquant", "Veuillez sélectionner un type de prestataire.");
            return false;
        }
        if (txtNom.getText().trim().isEmpty()) {
            afficherAvertissement("Champ manquant", "Veuillez entrer un nom.");
            return false;
        }
        if (txtTelephone.getText().trim().isEmpty()) {
            afficherAvertissement("Champ manquant", "Veuillez entrer un téléphone.");
            return false;
        }
        if (txtPrix.getText().trim().isEmpty()) {
            afficherAvertissement("Champ manquant", "Veuillez entrer un prix.");
            return false;
        }
        try {
            Double.parseDouble(txtPrix.getText());
        } catch (NumberFormatException e) {
            afficherAvertissement("Format invalide", "Le prix doit être un nombre.");
            return false;
        }
        return true;
    }

    private void viderChamps() {
        cmbType.setValue(null);
        txtNom.clear();
        txtTelephone.clear();
        txtEmail.clear();
        txtAdresse.clear();
        txtPrix.clear();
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
