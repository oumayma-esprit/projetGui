package service;

import dao.DinerDAO;
import entite.Diner;
import entite.TypeDiner;

import java.sql.SQLException;
import java.util.List;

public class DinerService {

    private final DinerDAO dao = new DinerDAO();

    public boolean ajouter(Diner d) throws SQLException {
        return dao.ajouter(d);
    }

    public List<Diner> readAll() throws SQLException {
        return dao.findAll();
    }

    public Diner findById(String id) throws SQLException {
        return dao.findById(id);
    }

    public boolean modifier(Diner d) throws SQLException {
        return dao.modifier(d);
    }

    public boolean supprimer(String id) throws SQLException {
        return dao.supprimer(id);
    }

    // Recherche et filtrage
    public List<Diner> filtrerParType(TypeDiner type) throws SQLException {
        return dao.findByType(type);
    }

    public List<Diner> filtrerParUserId(String userId) throws SQLException {
        return dao.findByUserId(userId);
    }
}

