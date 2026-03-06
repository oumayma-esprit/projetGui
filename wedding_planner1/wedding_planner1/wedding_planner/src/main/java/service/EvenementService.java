package service;

import dao.EvenementDAO;
import entite.Evenement;
import entite.TypeEvenement;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class EvenementService {

    private final EvenementDAO dao = new EvenementDAO();

    public boolean ajouter(Evenement e) throws SQLException {
        return dao.ajouter(e);
    }

    public List<Evenement> readAll() throws SQLException {
        return dao.findAll();
    }

    // AJOUTEZ CETTE MÉTHODE
    public Evenement findById(String id) throws SQLException {
        return dao.findById(id);
    }

    public void modifier(Evenement e) throws SQLException {
        dao.modifier(e);
    }

    // CORRIGEZ CETTE MÉTHODE
    public boolean supprimer(String id) throws SQLException {
        return dao.supprimer(id);
    }

    // Recherche et filtrage
    public List<Evenement> filtrerParType(TypeEvenement type) throws SQLException {
        return dao.findByType(type);
    }

    public List<Evenement> filtrerParLieu(String lieu) throws SQLException {
        return dao.findByLieu(lieu);
    }

    public List<Evenement> filtrerParDate(LocalDateTime date) throws SQLException {
        return dao.findByDate(date);
    }

    public List<Evenement> filtrerParPlageDates(LocalDateTime dateDebut, LocalDateTime dateFin) throws SQLException {
        return dao.findByDateRange(dateDebut, dateFin);
    }

    public List<Evenement> rechercher(TypeEvenement type, String lieu, LocalDateTime dateDebut, LocalDateTime dateFin) throws SQLException {
        return dao.search(type, lieu, dateDebut, dateFin);
    }
}