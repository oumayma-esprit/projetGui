package dao;

import entite.Evenement;
import entite.TypeEvenement;
import utils.DataSource;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class EvenementDAO {

    private final Connection con;

    public EvenementDAO() {
        this.con = DataSource.getInstance().getCon();
        if (this.con == null) {
            throw new RuntimeException("Impossible d'établir la connexion à la base de données. Vérifiez que MySQL est démarré et que la dépendance MySQL Connector/J est ajoutée.");
        }
    }

    // CREATE
    public boolean ajouter(Evenement e) throws SQLException {
        String sql = """
            INSERT INTO evenements
            (id, user_id, type, lieu, date_event, cout, notes, description)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

        PreparedStatement ps = con.prepareStatement(sql);
        String id = UUID.randomUUID().toString();
        ps.setString(1, id);
        ps.setString(2, e.getUserId());
        ps.setString(3, e.getType().name());
        ps.setString(4, e.getLieu());
        ps.setTimestamp(5, Timestamp.valueOf(e.getDate()));
        ps.setDouble(6, e.getCout());
        ps.setString(7, e.getNotes());
        ps.setString(8, e.getDescription());

        int result = ps.executeUpdate();
        if (result > 0) {
            e.setId(id); // Mettre à jour l'ID de l'événement
            return true;
        }
        return false;
    }

    // READ ALL
    public List<Evenement> findAll() throws SQLException {
        List<Evenement> list = new ArrayList<>();
        String sql = "SELECT * FROM evenements ORDER BY date_event";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(mapResultSetToEvenement(rs));
        }
        return list;
    }

    // UPDATE
    public void modifier(Evenement e) throws SQLException {
        String sql = """
            UPDATE evenements SET
            type=?, lieu=?, date_event=?, cout=?, notes=?, description=?
            WHERE id=?
        """;

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, e.getType().name());
        ps.setString(2, e.getLieu());
        ps.setTimestamp(3, Timestamp.valueOf(e.getDate()));
        ps.setDouble(4, e.getCout());
        ps.setString(5, e.getNotes());
        ps.setString(6, e.getDescription());
        ps.setString(7, e.getId());

        ps.executeUpdate();
    }

    // DELETE
    public void supprimer(String id) throws SQLException {
        String sql = "DELETE FROM evenements WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, id);
        ps.executeUpdate();
    }

    // SEARCH BY TYPE
    public List<Evenement> findByType(TypeEvenement type) throws SQLException {
        List<Evenement> list = new ArrayList<>();
        String sql = "SELECT * FROM evenements WHERE type=?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, type.name());

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(mapResultSetToEvenement(rs));
        }
        return list;
    }

    // SEARCH BY LIEU
    public List<Evenement> findByLieu(String lieu) throws SQLException {
        List<Evenement> list = new ArrayList<>();
        String sql = "SELECT * FROM evenements WHERE lieu LIKE ?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, "%" + lieu + "%"); // Recherche partielle

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(mapResultSetToEvenement(rs));
        }
        return list;
    }

    // SEARCH BY DATE (date exacte)
    public List<Evenement> findByDate(LocalDateTime date) throws SQLException {
        List<Evenement> list = new ArrayList<>();
        String sql = "SELECT * FROM evenements WHERE DATE(date_event) = DATE(?)";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setTimestamp(1, Timestamp.valueOf(date));

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(mapResultSetToEvenement(rs));
        }
        return list;
    }

    // SEARCH BY DATE RANGE (plage de dates)
    public List<Evenement> findByDateRange(LocalDateTime dateDebut, LocalDateTime dateFin) throws SQLException {
        List<Evenement> list = new ArrayList<>();
        String sql = "SELECT * FROM evenements WHERE date_event BETWEEN ? AND ? ORDER BY date_event";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setTimestamp(1, Timestamp.valueOf(dateDebut));
        ps.setTimestamp(2, Timestamp.valueOf(dateFin));

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(mapResultSetToEvenement(rs));
        }
        return list;
    }

    // SEARCH COMBINED (type, lieu, date)
    public List<Evenement> search(TypeEvenement type, String lieu, LocalDateTime dateDebut, LocalDateTime dateFin) throws SQLException {
        List<Evenement> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM evenements WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (type != null) {
            sql.append(" AND type = ?");
            params.add(type.name());
        }
        if (lieu != null && !lieu.trim().isEmpty()) {
            sql.append(" AND lieu LIKE ?");
            params.add("%" + lieu + "%");
        }
        if (dateDebut != null) {
            sql.append(" AND date_event >= ?");
            params.add(Timestamp.valueOf(dateDebut));
        }
        if (dateFin != null) {
            sql.append(" AND date_event <= ?");
            params.add(Timestamp.valueOf(dateFin));
        }
        sql.append(" ORDER BY date_event");

        PreparedStatement ps = con.prepareStatement(sql.toString());
        for (int i = 0; i < params.size(); i++) {
            ps.setObject(i + 1, params.get(i));
        }

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(mapResultSetToEvenement(rs));
        }
        return list;
    }

    // Helper method to map ResultSet to Evenement (évite la duplication de code)
    private Evenement mapResultSetToEvenement(ResultSet rs) throws SQLException {
        Evenement e = new Evenement(
                rs.getString("id"),
                rs.getString("user_id"),
                TypeEvenement.valueOf(rs.getString("type")),
                rs.getString("lieu"),
                rs.getTimestamp("date_event").toLocalDateTime(),
                rs.getDouble("cout"),
                rs.getString("notes")
        );
        // Définir description séparément car elle n'est pas dans le constructeur
        e.setDescription(rs.getString("description"));
        return e;
    }
}
