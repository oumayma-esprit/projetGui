package ui.controller;

import entite.Invite;
import entite.StatutInvite;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import service.InviteService;

import java.sql.SQLException;
import java.util.UUID;

public class InviteController {

    @FXML private TableView<Invite> tableInvites;
    @FXML private TableColumn<Invite, String> colNom;
    @FXML private TableColumn<Invite, String> colTelephone;
    @FXML private TableColumn<Invite, String> colEmail;
    @FXML private TableColumn<Invite, String> colStatut;
    @FXML private TableColumn<Invite, Integer> colAccompagnants;
    @FXML private TableColumn<Invite, String> colNotes;

    @FXML private TextField txtNom;
    @FXML private TextField txtTelephone;
    @FXML private TextField txtEmail;
    @FXML private ComboBox<StatutInvite> cmbStatut;
    @FXML private Spinner<Integer> spnAccompagnants;
    @FXML private TextArea txtNotes;
    @FXML private Button btnAjouter;
    @FXML private Button btnModifier;
    @FXML private Button btnSupprimer;
    @FXML private Button btnRafraichir;
    @FXML private ComboBox<StatutInvite> cmbFiltreStatut;
    @FXML private Button btnFiltrer;

    private final InviteService service = new InviteService();
    private final ObservableList<Invite> invites = FXCollections.observableArrayList();
    private Invite inviteSelectionne = null;

    @FXML
    public void initialize() {
        // Configuration des colonnes
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colTelephone.setCellValueFactory(new PropertyValueFactory<>("telephone"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colStatut.setCellValueFactory(cellData ->
            new javafx.beans.property.SimpleStringProperty(cellData.getValue().getStatut().toString()));
        colAccompagnants.setCellValueFactory(new PropertyValueFactory<>("nombreAccompagnants"));
        colNotes.setCellValueFactory(new PropertyValueFactory<>("notes"));

        tableInvites.setItems(invites);

        // Configuration des ComboBox
        cmbStatut.setItems(FXCollections.observableArrayList(StatutInvite.values()));
        cmbFiltreStatut.setItems(FXCollections.observableArrayList(StatutInvite.values()));

        // Configuration du Spinner
        SpinnerValueFactory<Integer> valueFactory =
            new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10, 0);
        spnAccompagnants.setValueFactory(valueFactory);

        // Listener pour la sélection dans la table
        tableInvites.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldSelection, newSelection) -> {
                if (newSelection != null) {
                    afficherDetailsInvite(newSelection);
                }
            }
        );

        // Charger les données
        chargerInvites();
    }

    private void chargerInvites() {
        try {
            invites.clear();
            invites.addAll(service.readAll());
        } catch (SQLException e) {
            afficherErreur("Erreur de chargement", "Impossible de charger les invités: " + e.getMessage());
        }
    }

    private void afficherDetailsInvite(Invite invite) {
        inviteSelectionne = invite;
        txtNom.setText(invite.getNom());
        txtTelephone.setText(invite.getTelephone());
        txtEmail.setText(invite.getEmail());
        cmbStatut.setValue(invite.getStatut());
        spnAccompagnants.getValueFactory().setValue(invite.getNombreAccompagnants());
        txtNotes.setText(invite.getNotes());
    }

    @FXML
    private void handleAjouter() {
        try {
            if (!validerChamps()) {
                return;
            }

            Invite nouvelInvite = new Invite();
            nouvelInvite.setId(UUID.randomUUID().toString());
            nouvelInvite.setUserId("USER_DEFAULT");
            nouvelInvite.setNom(txtNom.getText());
            nouvelInvite.setTelephone(txtTelephone.getText());
            nouvelInvite.setEmail(txtEmail.getText());
            nouvelInvite.setStatut(cmbStatut.getValue());
            nouvelInvite.setNombreAccompagnants(spnAccompagnants.getValue());
            nouvelInvite.setNotes(txtNotes.getText());

            if (service.ajouter(nouvelInvite)) {
                afficherInfo("Succès", "Invité ajouté avec succès !");
                chargerInvites();
                viderChamps();
            }
        } catch (SQLException e) {
            afficherErreur("Erreur d'ajout", "Impossible d'ajouter l'invité: " + e.getMessage());
        }
    }

    @FXML
    private void handleModifier() {
        if (inviteSelectionne == null) {
            afficherAvertissement("Aucune sélection", "Veuillez sélectionner un invité à modifier.");
            return;
        }

        try {
            if (!validerChamps()) {
                return;
            }

            inviteSelectionne.setNom(txtNom.getText());
            inviteSelectionne.setTelephone(txtTelephone.getText());
            inviteSelectionne.setEmail(txtEmail.getText());
            inviteSelectionne.setStatut(cmbStatut.getValue());
            inviteSelectionne.setNombreAccompagnants(spnAccompagnants.getValue());
            inviteSelectionne.setNotes(txtNotes.getText());

            service.modifier(inviteSelectionne);
            afficherInfo("Succès", "Invité modifié avec succès !");
            chargerInvites();
            viderChamps();
            inviteSelectionne = null;
        } catch (SQLException e) {
            afficherErreur("Erreur de modification", "Impossible de modifier l'invité: " + e.getMessage());
        }
    }

    @FXML
    private void handleSupprimer() {
        Invite selected = tableInvites.getSelectionModel().getSelectedItem();
        if (selected == null) {
            afficherAvertissement("Aucune sélection", "Veuillez sélectionner un invité à supprimer.");
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation");
        confirmation.setHeaderText("Supprimer l'invité ?");
        confirmation.setContentText("Êtes-vous sûr de vouloir supprimer cet invité ?");

        confirmation.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    if (service.supprimer(selected.getId())) {
                        afficherInfo("Succès", "Invité supprimé avec succès !");
                        chargerInvites();
                        viderChamps();
                        inviteSelectionne = null;
                    }
                } catch (SQLException e) {
                    afficherErreur("Erreur de suppression", "Impossible de supprimer l'invité: " + e.getMessage());
                }
            }
        });
    }

    @FXML
    private void handleRafraichir() {
        chargerInvites();
        viderChamps();
        inviteSelectionne = null;
        cmbFiltreStatut.setValue(null);
    }

    @FXML
    private void handleFiltrer() {
        if (cmbFiltreStatut.getValue() == null) {
            chargerInvites();
            return;
        }

        try {
            invites.clear();
            invites.addAll(service.filtrerParStatut(cmbFiltreStatut.getValue()));
        } catch (SQLException e) {
            afficherErreur("Erreur de filtrage", "Impossible de filtrer les invités: " + e.getMessage());
        }
    }

    private boolean validerChamps() {
        if (txtNom.getText().trim().isEmpty()) {
            afficherAvertissement("Champ manquant", "Veuillez entrer un nom.");
            return false;
        }
        if (txtTelephone.getText().trim().isEmpty()) {
            afficherAvertissement("Champ manquant", "Veuillez entrer un téléphone.");
            return false;
        }
        if (cmbStatut.getValue() == null) {
            afficherAvertissement("Champ manquant", "Veuillez sélectionner un statut.");
            return false;
        }
        return true;
    }

    private void viderChamps() {
        txtNom.clear();
        txtTelephone.clear();
        txtEmail.clear();
        cmbStatut.setValue(null);
        spnAccompagnants.getValueFactory().setValue(0);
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
