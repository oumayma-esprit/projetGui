package dao;

import entite.Diner;
import entite.Plat;
import entite.TypeDiner;
import entite.TypePlat;
import utils.DataSource;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class DinerDAO {

    private final Connection con;

    public DinerDAO() {
        this.con = DataSource.getInstance().getCon();
        if (this.con == null) {
            throw new RuntimeException("Impossible d'établir la connexion à la base de données. Vérifiez que MySQL est démarré et que la dépendance MySQL Connector/J est ajoutée.");
        }
    }

    // CREATE
    public boolean ajouter(Diner d) throws SQLException {
        // Calculer le total avant d'insérer
        d.calculerTotal();
        
        String sql = """
            INSERT INTO diners
            (id, user_id, type, nombre_serveurs, reduction, total)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        String dinerId = UUID.randomUUID().toString();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, dinerId);
        ps.setString(2, d.getUserId());
        ps.setString(3, d.getType().name());
        ps.setInt(4, d.getNombreServeurs());
        ps.setDouble(5, d.getReduction());
        ps.setDouble(6, d.getTotal());

        int result = ps.executeUpdate();
        
        if (result > 0) {
            d.setId(dinerId);
            // Insérer les entrées
            insererPlats(d.getId(), d.getEntrees(), TypePlat.ENTREE);
            // Insérer les plats principaux
            insererPlats(d.getId(), d.getPlats(), TypePlat.PLAT_PRINCIPAL);
            // Insérer les desserts
            insererPlats(d.getId(), d.getDesserts(), TypePlat.DESSERT);
            return true;
        }
        return false;
    }

    // Helper method pour insérer les plats
    private void insererPlats(String dinerId, List<Plat> plats, TypePlat typePlat) throws SQLException {
        if (plats == null || plats.isEmpty()) {
            return;
        }

        String sql = "INSERT INTO plats (id, diner_id, nom, prix, type_plat) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        for (Plat plat : plats) {
            ps.setString(1, UUID.randomUUID().toString());
            ps.setString(2, dinerId);
            ps.setString(3, plat.getNom());
            ps.setDouble(4, plat.getPrix());
            ps.setString(5, typePlat.name());
            ps.addBatch();
        }
        ps.executeBatch();
    }

    // READ ALL
    public List<Diner> findAll() throws SQLException {
        List<Diner> list = new ArrayList<>();
        String sql = "SELECT * FROM diners ORDER BY created_at DESC";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            Diner d = mapResultSetToDiner(rs);
            // Charger les plats pour ce dîner
            chargerPlats(d);
            list.add(d);
        }
        return list;
    }

    // READ BY ID
    public Diner findById(String id) throws SQLException {
        String sql = "SELECT * FROM diners WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, id);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            Diner d = mapResultSetToDiner(rs);
            chargerPlats(d);
            return d;
        }
        return null;
    }

    // Helper method pour charger les plats d'un dîner
    private void chargerPlats(Diner d) throws SQLException {
        String sql = "SELECT * FROM plats WHERE diner_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, d.getId());

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Plat plat = new Plat(
                    rs.getString("id"),
                    rs.getString("nom"),
                    rs.getDouble("prix"),
                    TypePlat.valueOf(rs.getString("type_plat"))
            );

            switch (plat.getType()) {
                case ENTREE -> d.getEntrees().add(plat);
                case PLAT_PRINCIPAL -> d.getPlats().add(plat);
                case DESSERT -> d.getDesserts().add(plat);
            }
        }
    }

    // UPDATE
    public boolean modifier(Diner d) throws SQLException {
        // Calculer le total avant de mettre à jour
        d.calculerTotal();

        String sql = """
            UPDATE diners SET
            type=?, nombre_serveurs=?, reduction=?, total=?
            WHERE id=?
        """;

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, d.getType().name());
        ps.setInt(2, d.getNombreServeurs());
        ps.setDouble(3, d.getReduction());
        ps.setDouble(4, d.getTotal());
        ps.setString(5, d.getId());

        int result = ps.executeUpdate();

        if (result > 0) {
            // Supprimer les anciens plats
            supprimerPlats(d.getId());
            // Insérer les nouveaux plats
            insererPlats(d.getId(), d.getEntrees(), TypePlat.ENTREE);
            insererPlats(d.getId(), d.getPlats(), TypePlat.PLAT_PRINCIPAL);
            insererPlats(d.getId(), d.getDesserts(), TypePlat.DESSERT);
            return true;
        }
        return false;
    }

    // Helper method pour supprimer les plats d'un dîner
    private void supprimerPlats(String dinerId) throws SQLException {
        String sql = "DELETE FROM plats WHERE diner_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, dinerId);
        ps.executeUpdate();
    }

    // DELETE
    public boolean supprimer(String id) throws SQLException {
        // Les plats seront supprimés automatiquement grâce à ON DELETE CASCADE
        String sql = "DELETE FROM diners WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, id);
        int result = ps.executeUpdate();
        return result > 0;
    }

    // SEARCH BY TYPE
    public List<Diner> findByType(TypeDiner type) throws SQLException {
        List<Diner> list = new ArrayList<>();
        String sql = "SELECT * FROM diners WHERE type = ? ORDER BY created_at DESC";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, type.name());

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Diner d = mapResultSetToDiner(rs);
            chargerPlats(d);
            list.add(d);
        }
        return list;
    }

    // SEARCH BY USER ID
    public List<Diner> findByUserId(String userId) throws SQLException {
        List<Diner> list = new ArrayList<>();
        String sql = "SELECT * FROM diners WHERE user_id = ? ORDER BY created_at DESC";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, userId);

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Diner d = mapResultSetToDiner(rs);
            chargerPlats(d);
            list.add(d);
        }
        return list;
    }

    // Helper method to map ResultSet to Diner
    private Diner mapResultSetToDiner(ResultSet rs) throws SQLException {
        Diner d = new Diner();
        d.setId(rs.getString("id"));
        d.setUserId(rs.getString("user_id"));
        d.setType(TypeDiner.valueOf(rs.getString("type")));
        d.setNombreServeurs(rs.getInt("nombre_serveurs"));
        d.setReduction(rs.getDouble("reduction"));
        d.setTotal(rs.getDouble("total"));
        return d;
    }
}

