package dao;

import entite.Invite;
import entite.StatutInvite;
import utils.DataSource;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class InviteDAO {

    private final Connection con;

    public InviteDAO() {
        this.con = DataSource.getInstance().getCon();
        if (this.con == null) {
            throw new RuntimeException("Connexion BD impossible (Invite)");
        }
    }

    public boolean ajouter(Invite i) throws SQLException {
        String sql = """
            INSERT INTO invites
            (id, user_id, nom, telephone, email, statut, nombre_accompagnants, notes)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

        PreparedStatement ps = con.prepareStatement(sql);
        String id = UUID.randomUUID().toString();

        ps.setString(1, id);
        ps.setString(2, i.getUserId());
        ps.setString(3, i.getNom());
        ps.setString(4, i.getTelephone());
        ps.setString(5, i.getEmail());
        ps.setString(6, i.getStatut().name());
        ps.setInt(7, i.getNombreAccompagnants());
        ps.setString(8, i.getNotes());

        int res = ps.executeUpdate();
        if (res > 0) {
            i.setId(id);
            return true;
        }
        return false;
    }

    public List<Invite> findAll() throws SQLException {
        List<Invite> list = new ArrayList<>();
        String sql = "SELECT * FROM invites";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(map(rs));
        }
        return list;
    }

    public void modifier(Invite i) throws SQLException {
        String sql = """
            UPDATE invites SET
            nom=?, telephone=?, email=?, statut=?, nombre_accompagnants=?, notes=?
            WHERE id=?
        """;

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, i.getNom());
        ps.setString(2, i.getTelephone());
        ps.setString(3, i.getEmail());
        ps.setString(4, i.getStatut().name());
        ps.setInt(5, i.getNombreAccompagnants());
        ps.setString(6, i.getNotes());
        ps.setString(7, i.getId());

        ps.executeUpdate();
    }

    public boolean supprimer(String id) throws SQLException {
        String sql = "DELETE FROM invites WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, id);
        ps.executeUpdate();
        return false;
    }

    public List<Invite> findByStatut(StatutInvite statut) throws SQLException {
        String sql = "SELECT * FROM invites WHERE statut=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, statut.name());
        ResultSet rs = ps.executeQuery();

        List<Invite> list = new ArrayList<>();
        while (rs.next()) list.add(map(rs));
        return list;
    }

    public List<Invite> findByNom(String nom) throws SQLException {
        String sql = "SELECT * FROM invites WHERE nom LIKE ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, "%" + nom + "%");
        ResultSet rs = ps.executeQuery();

        List<Invite> list = new ArrayList<>();
        while (rs.next()) list.add(map(rs));
        return list;
    }

    public List<Invite> findByTelephone(String tel) throws SQLException {
        String sql = "SELECT * FROM invites WHERE telephone LIKE ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, "%" + tel + "%");
        ResultSet rs = ps.executeQuery();

        List<Invite> list = new ArrayList<>();
        while (rs.next()) list.add(map(rs));
        return list;
    }

    public List<Invite> search(StatutInvite statut, String nom) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT * FROM invites WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (statut != null) {
            sql.append(" AND statut=?");
            params.add(statut.name());
        }
        if (nom != null && !nom.isEmpty()) {
            sql.append(" AND nom LIKE ?");
            params.add("%" + nom + "%");
        }

        PreparedStatement ps = con.prepareStatement(sql.toString());
        for (int i = 0; i < params.size(); i++) {
            ps.setObject(i + 1, params.get(i));
        }

        ResultSet rs = ps.executeQuery();
        List<Invite> list = new ArrayList<>();
        while (rs.next()) list.add(map(rs));
        return list;
    }

    private Invite map(ResultSet rs) throws SQLException {
        return new Invite(
                rs.getString("id"),
                rs.getString("user_id"),
                rs.getString("nom"),
                rs.getString("telephone"),
                rs.getString("email"),
                StatutInvite.valueOf(rs.getString("statut")),
                rs.getInt("nombre_accompagnants"),
                rs.getString("notes")
        );
    }
}