package dao;

import entite.Prestataire;
import entite.TypePrestataire;
import utils.DataSource;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PrestataireDAO {

    private Connection con = DataSource.getInstance().getCon();

    public boolean ajouter(Prestataire p) throws SQLException {
        String sql = "INSERT INTO prestataire (nom, type, prix, contact) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, p.getNom());
        ps.setString(2, p.getType().name());
        ps.setDouble(3, p.getPrix());
        ps.setString(4, p.getContact());
        return ps.executeUpdate() > 0;
    }

    public List<Prestataire> readAll() throws SQLException {
        List<Prestataire> list = new ArrayList<>();
        String sql = "SELECT * FROM prestataire";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(new Prestataire(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    TypePrestataire.valueOf(rs.getString("type")),
                    rs.getDouble("prix"),
                    rs.getString("contact")
            ));
        }
        return list;
    }

    public List<Prestataire> findByType(TypePrestataire type) throws SQLException {
        List<Prestataire> list = new ArrayList<>();
        String sql = "SELECT * FROM prestataire WHERE type = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, type.name());
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(new Prestataire(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    type,
                    rs.getDouble("prix"),
                    rs.getString("contact")
            ));
        }
        return list;
    }
}
