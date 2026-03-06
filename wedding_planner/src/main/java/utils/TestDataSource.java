package utils;

import java.sql.Connection;

public class TestDataSource {
    public static void main(String[] args) {
        // Test du pattern Singleton
        DataSource data1 = DataSource.getInstance();
        DataSource data2 = DataSource.getInstance();

        System.out.println("data1 : " + data1);
        System.out.println("data2 : " + data2);
        System.out.println("Les deux instances sont identiques : " + (data1 == data2));

        Connection c1 = data1.getCon();
        Connection c2 = data2.getCon();

        System.out.println("c1 : " + c1);
        System.out.println("c2 : " + c2);
        System.out.println("Les deux connexions sont identiques : " + (c1 == c2));

        // Test avec getInstance() directement
        Connection c3 = DataSource.getInstance().getCon();
        System.out.println("c3 : " + c3);
        System.out.println("c3 est identique à c1 : " + (c3 == c1));
    }
}

