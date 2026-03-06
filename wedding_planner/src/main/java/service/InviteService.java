package service;

import dao.InviteDAO;
import entite.Invite;

import java.sql.SQLException;
import java.util.List;

public class InviteService {

    private final InviteDAO dao = new InviteDAO();

    public boolean ajouter(Invite i) throws SQLException {
        return dao.ajouter(i);
    }

    public List<Invite> readAll() throws SQLException {
        return dao.findAll();
    }

    public Invite findById(String id) throws SQLException {
        return dao.findById(id);
    }

    public boolean modifier(Invite i) throws SQLException {
        return dao.modifier(i);
    }

    public boolean supprimer(String id) throws SQLException {
        return dao.supprimer(id);
    }

    // Recherche
    public List<Invite> filtrerParEvenement(String evenementId) throws SQLException {
        return dao.findByEvenement(evenementId);
    }
}
