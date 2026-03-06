package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataSource {

    private static DataSource ds;
    private Connection con;
    private String url = DBConfig.URL;
    private String user = DBConfig.USER;
    private String password = DBConfig.PASSWORD;

    private DataSource() {
        try {
            // Charger explicitement le driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);
            System.out.println("Connexion à la base de données réussie !");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver MySQL non trouvé ! Vérifiez que la dépendance est ajoutée dans pom.xml");
            System.err.println("Erreur : " + e.getMessage());
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Erreur connexion DB : " + e.getMessage());
            e.printStackTrace();
        }
    }

    public Connection getCon() {
        return con;
    }

    public static DataSource getInstance() {
        if (ds == null) {
            ds = new DataSource();
        }
        return ds;
    }
}

