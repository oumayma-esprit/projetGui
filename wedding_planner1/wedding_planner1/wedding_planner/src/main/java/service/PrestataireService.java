package service;

import dao.PrestataireDAO;
import entite.Prestataire;
import entite.TypePrestataire;

import java.sql.SQLException;
import java.util.List;

public class PrestataireService {

    private final PrestataireDAO dao = new PrestataireDAO();

    // CRUD
    public boolean ajouter(Prestataire p) throws SQLException {
        return dao.ajouter(p);
    }

    public List<Prestataire> readAll() throws SQLException {
        return dao.findAll();
    }

    public List<Prestataire> findById(String id) throws SQLException {
        return dao.findByNom(id);
    }

    public boolean modifier(Prestataire p) throws SQLException {
        dao.modifier(p);
        return true;
    }

    public boolean supprimer(String id) throws SQLException {
        return dao.supprimer(id);
    }

    // Filtres & recherches
    public List<Prestataire> filtrerParType(TypePrestataire type) throws SQLException {
        return dao.findByType(type);
    }

    public List<Prestataire> filtrerParNom(String nom) throws SQLException {
        return dao.findByNom(nom);
    }

    public List<Prestataire> filtrerParPrixMax(double prixMax) throws SQLException {
        return dao.findByPrixMax(prixMax);
    }

    public List<Prestataire> rechercher(TypePrestataire type, String nom, Double prixMax) throws SQLException {
        return dao.search(type, nom, prixMax);
    }
}