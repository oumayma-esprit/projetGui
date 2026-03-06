package dao;

import entite.Prestataire;
import entite.TypePrestataire;
import utils.DataSource;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PrestataireDAO {

    private final Connection con = DataSource.getInstance().getCon();

    public PrestataireDAO() {
        if (con == null) {
            throw new RuntimeException("Connexion BD impossible (Prestataire)");
        }
    }

    public boolean ajouter(Prestataire p) throws SQLException {
        String sql = """
            INSERT INTO prestataires
            (id, user_id, type, nom, telephone, email, adresse, prix, notes)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        PreparedStatement ps = con.prepareStatement(sql);
        String id = UUID.randomUUID().toString();

        ps.setString(1, id);
        ps.setString(2, p.getUserId());
        ps.setString(3, p.getType().name());
        ps.setString(4, p.getNom());
        ps.setString(5, p.getTelephone());
        ps.setString(6, p.getEmail());
        ps.setString(7, p.getAdresse());
        ps.setDouble(8, p.getPrix());
        ps.setString(9, p.getNotes());

        int res = ps.executeUpdate();
        if (res > 0) {
            p.setId(id);
            return true;
        }
        return false;
    }

    public List<Prestataire> findAll() throws SQLException {
        List<Prestataire> list = new ArrayList<>();
        String sql = "SELECT * FROM prestataires";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(map(rs));
        }
        return list;
    }

    public void modifier(Prestataire p) throws SQLException {
        String sql = """
            UPDATE prestataires SET
            nom=?, type=?, telephone=?, email=?, adresse=?, prix=?, notes=?
            WHERE id=?
        """;

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, p.getNom());
        ps.setString(2, p.getType().name());
        ps.setString(3, p.getTelephone());
        ps.setString(4, p.getEmail());
        ps.setString(5, p.getAdresse());
        ps.setDouble(6, p.getPrix());
        ps.setString(7, p.getNotes());
        ps.setString(8, p.getId());

        ps.executeUpdate();
    }

    public boolean supprimer(String id) throws SQLException {
        PreparedStatement ps = con.prepareStatement(
                "DELETE FROM prestataires WHERE id=?"
        );
        ps.setString(1, id);
        ps.executeUpdate();
        return false;
    }

    public List<Prestataire> findByType(TypePrestataire type) throws SQLException {
        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM prestataires WHERE type=?"
        );
        ps.setString(1, type.name());
        ResultSet rs = ps.executeQuery();

        List<Prestataire> list = new ArrayList<>();
        while (rs.next()) list.add(map(rs));
        return list;
    }

    public List<Prestataire> findByNom(String nom) throws SQLException {
        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM prestataires WHERE nom LIKE ?"
        );
        ps.setString(1, "%" + nom + "%");
        ResultSet rs = ps.executeQuery();

        List<Prestataire> list = new ArrayList<>();
        while (rs.next()) list.add(map(rs));
        return list;
    }

    public List<Prestataire> findByPrixMax(double prixMax) throws SQLException {
        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM prestataires WHERE prix <= ?"
        );
        ps.setDouble(1, prixMax);
        ResultSet rs = ps.executeQuery();

        List<Prestataire> list = new ArrayList<>();
        while (rs.next()) list.add(map(rs));
        return list;
    }

    public List<Prestataire> search(TypePrestataire type, String nom, Double prixMax) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT * FROM prestataires WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (type != null) {
            sql.append(" AND type=?");
            params.add(type.name());
        }
        if (nom != null && !nom.isEmpty()) {
            sql.append(" AND nom LIKE ?");
            params.add("%" + nom + "%");
        }
        if (prixMax != null) {
            sql.append(" AND prix <= ?");
            params.add(prixMax);
        }

        PreparedStatement ps = con.prepareStatement(sql.toString());
        for (int i = 0; i < params.size(); i++) {
            ps.setObject(i + 1, params.get(i));
        }

        ResultSet rs = ps.executeQuery();
        List<Prestataire> list = new ArrayList<>();
        while (rs.next()) list.add(map(rs));
        return list;
    }

    // Méthode map corrigée pour gérer le cas où le type est null en base
    private Prestataire map(ResultSet rs) throws SQLException {
        String typeStr = rs.getString("type");
        TypePrestataire type;
        if (typeStr == null) {
            type = TypePrestataire.AUTRE; // Valeur par défaut
        } else {
            try {
                type = TypePrestataire.valueOf(typeStr);
            } catch (IllegalArgumentException e) {
                // En cas de valeur inconnue, on met une valeur par défaut
                type = TypePrestataire.AUTRE;
            }
        }

        return new Prestataire(
                rs.getString("id"),
                rs.getString("user_id"),
                type,
                rs.getString("nom"),
                rs.getString("telephone"),
                rs.getString("email"),
                rs.getString("adresse"),
                rs.getDouble("prix"),
                rs.getString("notes")
        );
    }
}