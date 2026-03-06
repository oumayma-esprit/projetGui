package service;

import dao.InviteDAO;
import entite.Invite;
import entite.StatutInvite;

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

    // CORRECTION : Utiliser la méthode findById du DAO
    public List<Invite> findById(String id) throws SQLException {
        return dao.findByNom(id);
    }

    public boolean modifier(Invite i) throws SQLException {
        dao.modifier(i);
        return true;
    }

    public boolean supprimer(String id) throws SQLException {
        return dao.supprimer(id);
    }

    public List<Invite> filtrerParStatut(StatutInvite statut) throws SQLException {
        return dao.findByStatut(statut);
    }

    public List<Invite> rechercher(StatutInvite statut, String nom) throws SQLException {
        return dao.search(statut, nom);
    }
}