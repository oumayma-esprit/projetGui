package dao;

import entite.Invite;
import utils.DataSource;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InviteDAO {

    private Connection con = DataSource.getInstance().getCon();

    public boolean ajouter(Invite i) throws SQLException {
        String sql = "INSERT INTO invite (evenement_id, nom, telephone, presence) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, i.getEvenementId());
        ps.setString(2, i.getNom());
        ps.setString(3, i.getTelephone());
        ps.setBoolean(4, i.isPresence());
        return ps.executeUpdate() > 0;
    }

    public List<Invite> findByEvenement(int evenementId) throws SQLException {
        List<Invite> list = new ArrayList<>();
        String sql = "SELECT * FROM invite WHERE evenement_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, evenementId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(new Invite(
                    rs.getInt("id"),
                    evenementId,
                    rs.getString("nom"),
                    rs.getString("telephone"),
                    rs.getBoolean("presence")
            ));
        }
        return list;
    }
}
