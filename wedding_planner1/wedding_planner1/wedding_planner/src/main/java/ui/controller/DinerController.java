package ui.controller;

import entite.Diner;
import entite.TypeDiner;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import service.DinerService;

import java.sql.SQLException;
import java.util.UUID;

public class DinerController {

    @FXML private TableView<Diner> tableDiners;
    @FXML private TableColumn<Diner, String> colType;
    @FXML private TableColumn<Diner, Integer> colServeurs;
    @FXML private TableColumn<Diner, Double> colReduction;
    @FXML private TableColumn<Diner, Double> colTotal;

    @FXML private ComboBox<TypeDiner> cmbType;
    @FXML private Spinner<Integer> spnServeurs;
    @FXML private TextField txtReduction;
    @FXML private Label lblTotal;
    @FXML private Button btnAjouter;
    @FXML private Button btnModifier;
    @FXML private Button btnSupprimer;
    @FXML private Button btnRafraichir;
    @FXML private Button btnCalculer;
    @FXML private ComboBox<TypeDiner> cmbFiltreType;
    @FXML private Button btnFiltrer;

    private final DinerService service = new DinerService();
    private final ObservableList<Diner> diners = FXCollections.observableArrayList();
    private Diner dinerSelectionne = null;

    @FXML
    public void initialize() {
        // Configuration des colonnes
        colType.setCellValueFactory(cellData ->
            new javafx.beans.property.SimpleStringProperty(cellData.getValue().getType().toString()));
        colServeurs.setCellValueFactory(new PropertyValueFactory<>("nombreServeurs"));
        colReduction.setCellValueFactory(new PropertyValueFactory<>("reduction"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));

        tableDiners.setItems(diners);

        // Configuration des ComboBox
        cmbType.setItems(FXCollections.observableArrayList(TypeDiner.values()));
        cmbFiltreType.setItems(FXCollections.observableArrayList(TypeDiner.values()));

        // Configuration du Spinner
        SpinnerValueFactory<Integer> valueFactory =
            new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 20, 2);
        spnServeurs.setValueFactory(valueFactory);

        // Listener pour la sélection dans la table
        tableDiners.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldSelection, newSelection) -> {
                if (newSelection != null) {
                    afficherDetailsDiner(newSelection);
                }
            }
        );

        // Charger les données
        chargerDiners();
    }

    private void chargerDiners() {
        try {
            diners.clear();
            diners.addAll(service.readAll());
        } catch (SQLException e) {
            afficherErreur("Erreur de chargement", "Impossible de charger les diners: " + e.getMessage());
        }
    }

    private void afficherDetailsDiner(Diner diner) {
        dinerSelectionne = diner;
        cmbType.setValue(diner.getType());
        spnServeurs.getValueFactory().setValue(diner.getNombreServeurs());
        txtReduction.setText(String.valueOf(diner.getReduction()));
        lblTotal.setText(String.format("%.2f TND", diner.getTotal()));
    }

    @FXML
    private void handleAjouter() {
        try {
            if (!validerChamps()) {
                return;
            }

            Diner nouveauDiner = new Diner();
            nouveauDiner.setId(UUID.randomUUID().toString());
            nouveauDiner.setUserId("USER_DEFAULT");
            nouveauDiner.setType(cmbType.getValue());
            nouveauDiner.setNombreServeurs(spnServeurs.getValue());
            nouveauDiner.setReduction(Double.parseDouble(txtReduction.getText()));

            // Calculer le total
            nouveauDiner.calculerTotal();

            if (service.ajouter(nouveauDiner)) {
                afficherInfo("Succès", "Diner ajouté avec succès !");
                chargerDiners();
                viderChamps();
            }
        } catch (SQLException e) {
            afficherErreur("Erreur d'ajout", "Impossible d'ajouter le diner: " + e.getMessage());
        } catch (NumberFormatException e) {
            afficherErreur("Erreur", "La réduction doit être un nombre valide.");
        }
    }

    @FXML
    private void handleModifier() {
        if (dinerSelectionne == null) {
            afficherAvertissement("Aucune sélection", "Veuillez sélectionner un diner à modifier.");
            return;
        }

        try {
            if (!validerChamps()) {
                return;
            }

            dinerSelectionne.setType(cmbType.getValue());
            dinerSelectionne.setNombreServeurs(spnServeurs.getValue());
            dinerSelectionne.setReduction(Double.parseDouble(txtReduction.getText()));

            // Recalculer le total
            dinerSelectionne.calculerTotal();

            service.modifier(dinerSelectionne);
            afficherInfo("Succès", "Diner modifié avec succès !");
            chargerDiners();
            viderChamps();
            dinerSelectionne = null;
        } catch (SQLException e) {
            afficherErreur("Erreur de modification", "Impossible de modifier le diner: " + e.getMessage());
        } catch (NumberFormatException e) {
            afficherErreur("Erreur", "La réduction doit être un nombre valide.");
        }
    }

    @FXML
    private void handleSupprimer() {
        Diner selected = tableDiners.getSelectionModel().getSelectedItem();
        if (selected == null) {
            afficherAvertissement("Aucune sélection", "Veuillez sélectionner un diner à supprimer.");
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation");
        confirmation.setHeaderText("Supprimer le diner ?");
        confirmation.setContentText("Êtes-vous sûr de vouloir supprimer ce diner ?");

        confirmation.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    if (service.supprimer(selected.getId())) {
                        afficherInfo("Succès", "Diner supprimé avec succès !");
                        chargerDiners();
                        viderChamps();
                        dinerSelectionne = null;
                    }
                } catch (SQLException e) {
                    afficherErreur("Erreur de suppression", "Impossible de supprimer le diner: " + e.getMessage());
                }
            }
        });
    }

    @FXML
    private void handleRafraichir() {
        chargerDiners();
        viderChamps();
        dinerSelectionne = null;
        cmbFiltreType.setValue(null);
    }

    @FXML
    private void handleFiltrer() {
        if (cmbFiltreType.getValue() == null) {
            chargerDiners();
            return;
        }

        try {
            diners.clear();
            diners.addAll(service.filtrerParType(cmbFiltreType.getValue()));
        } catch (SQLException e) {
            afficherErreur("Erreur de filtrage", "Impossible de filtrer les diners: " + e.getMessage());
        }
    }

    @FXML
    private void handleCalculer() {
        try {
            if (!validerChamps()) {
                return;
            }

            // Créer un diner temporaire pour calculer le total
            Diner temp = new Diner();
            temp.setNombreServeurs(spnServeurs.getValue());
            temp.setReduction(Double.parseDouble(txtReduction.getText()));
            temp.calculerTotal();

            lblTotal.setText(String.format("%.2f TND", temp.getTotal()));
            afficherInfo("Calcul", "Total calculé: " + String.format("%.2f TND", temp.getTotal()));
        } catch (NumberFormatException e) {
            afficherErreur("Erreur", "Veuillez entrer des valeurs valides.");
        }
    }

    private boolean validerChamps() {
        if (cmbType.getValue() == null) {
            afficherAvertissement("Champ manquant", "Veuillez sélectionner un type de diner.");
            return false;
        }
        if (txtReduction.getText().trim().isEmpty()) {
            afficherAvertissement("Champ manquant", "Veuillez entrer une réduction (0-100).");
            return false;
        }
        try {
            double reduction = Double.parseDouble(txtReduction.getText());
            if (reduction < 0 || reduction > 100) {
                afficherAvertissement("Valeur invalide", "La réduction doit être entre 0 et 100.");
                return false;
            }
        } catch (NumberFormatException e) {
            afficherAvertissement("Format invalide", "La réduction doit être un nombre.");
            return false;
        }
        return true;
    }

    private void viderChamps() {
        cmbType.setValue(null);
        spnServeurs.getValueFactory().setValue(2);
        txtReduction.clear();
        lblTotal.setText("0.00 TND");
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
