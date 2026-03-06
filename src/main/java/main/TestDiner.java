package main;

import entite.Diner;
import entite.Plat;
import entite.TypeDiner;
import entite.TypePlat;
import service.DinerService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TestDiner {
    public static void main(String[] args) {

        DinerService ser = new DinerService();

        // Créer un dîner avec des plats
        Diner d = new Diner();
        d.setUserId("USER_UUID_123");
        d.setType(TypeDiner.MIXTE);
        d.setNombreServeurs(5);
        d.setReduction(10.0); // 10% de réduction

        // Ajouter des entrées
        List<Plat> entrees = new ArrayList<>();
        entrees.add(new Plat(null, "Salade tunisienne", 25.0, TypePlat.ENTREE));
        entrees.add(new Plat(null, "Brik à l'œuf", 30.0, TypePlat.ENTREE));
        d.setEntrees(entrees);

        // Ajouter des plats principaux
        List<Plat> plats = new ArrayList<>();
        plats.add(new Plat(null, "Couscous royal", 80.0, TypePlat.PLAT_PRINCIPAL));
        plats.add(new Plat(null, "Méchoui", 120.0, TypePlat.PLAT_PRINCIPAL));
        d.setPlats(plats);

        // Ajouter des desserts
        List<Plat> desserts = new ArrayList<>();
        desserts.add(new Plat(null, "Baklava", 20.0, TypePlat.DESSERT));
        desserts.add(new Plat(null, "Fruit de saison", 15.0, TypePlat.DESSERT));
        d.setDesserts(desserts);

        // Calculer le total (sera fait automatiquement dans ajouter())
        d.calculerTotal();
        System.out.println("Total calculé : " + d.getTotal() + " TND");

        try {
            System.out.println(ser.ajouter(d));
            System.out.println("Dîner ajouté avec succès !");
        } catch (SQLException ex) {
            System.out.println(ex);
        }

        List<Diner> list = null;

        try {
            list = ser.readAll();
        } catch (SQLException ex) {
            System.out.println(ex);
        }

        if (list != null) {
            System.out.println("\n=== Liste des dîners ===");
            list.stream().forEach(System.out::println);
            
            // Afficher les détails des plats pour le premier dîner
            if (!list.isEmpty()) {
                Diner premierDiner = list.get(0);
                System.out.println("\n=== Détails du premier dîner ===");
                System.out.println("Type: " + premierDiner.getType());
                System.out.println("Nombre de serveurs: " + premierDiner.getNombreServeurs());
                System.out.println("Réduction: " + premierDiner.getReduction() + "%");
                System.out.println("Total: " + premierDiner.getTotal() + " TND");
                System.out.println("\nEntrées:");
                premierDiner.getEntrees().forEach(System.out::println);
                System.out.println("\nPlats principaux:");
                premierDiner.getPlats().forEach(System.out::println);
                System.out.println("\nDesserts:");
                premierDiner.getDesserts().forEach(System.out::println);
            }
        }
    }
}

