package service;

import dao.ReservationPrestataireDAO;

import java.sql.SQLException;

public class ReservationPrestataireService {

    private final ReservationPrestataireDAO dao = new ReservationPrestataireDAO();

    public boolean affecterPrestataire(String evenementId, String prestataireId) throws SQLException {
        return dao.ajouter(evenementId, prestataireId);
    }

    public boolean supprimerAffectation(String evenementId, String prestataireId) throws SQLException {
        return dao.supprimer(evenementId, prestataireId);
    }
}
