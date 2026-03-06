package service;

import dao.PrestataireDAO;
import entite.Prestataire;
import entite.TypeService;

import java.sql.SQLException;
import java.util.List;

public class PrestataireService {

    private final PrestataireDAO dao = new PrestataireDAO();

    public boolean ajouter(Prestataire p) throws SQLException {
        return dao.ajouter(p);
    }

    public List<Prestataire> readAll() throws SQLException {
        return dao.findAll();
    }

    public Prestataire findById(String id) throws SQLException {
        return dao.findById(id);
    }

    public boolean modifier(Prestataire p) throws SQLException {
        return dao.modifier(p);
    }

    public boolean supprimer(String id) throws SQLException {
        return dao.supprimer(id);
    }

    // Recherche & filtrage
    public List<Prestataire> filtrerParType(TypeService type) throws SQLException {
        return dao.findByType(type);
    }

    public List<Prestataire> filtrerParPrixMax(double prix) throws SQLException {
        return dao.findByPrixMax(prix);
    }
}
