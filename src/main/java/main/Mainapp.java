package main;

import entite.Diner;
import entite.Evenement;
import entite.Plat;
import entite.TypeDiner;
import entite.TypeEvenement;
import entite.TypePlat;
import service.DinerService;
import service.EvenementService;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {

        System.out.println("=== TEST MODULE ÉVÉNEMENTS ===\n");
        testerEvenements();

        System.out.println("\n\n=== TEST MODULE DÎNER DE MARIAGE ===\n");
        testerDiner();
    }

    // Test du module Evenement
    private static void testerEvenements() {
        EvenementService ser = new EvenementService();

        Evenement e = new Evenement(
                null,
                "USER_UUID_123",
                TypeEvenement.MARIAGE,
                "Salle El Andalous",
                LocalDateTime.now(),
                6000,
                "Grande cérémonie"
        );

        try {
            System.out.println(ser.ajouter(e));
            System.out.println("Événement ajouté");
        } catch (SQLException ex) {
            System.out.println(ex);
        }

        List<Evenement> list = null;

        try {
            list = ser.readAll();
        } catch (SQLException ex) {
            System.out.println(ex);
        }

        if (list != null) {
            list.stream().forEach(System.out::println);
        }
    }

    // Test du module Diner
    private static void testerDiner() {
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
        entrees.add(new Plat(null, "Chorba", 20.0, TypePlat.ENTREE));
        d.setEntrees(entrees);

        // Ajouter des plats principaux
        List<Plat> plats = new ArrayList<>();
        plats.add(new Plat(null, "Couscous royal", 80.0, TypePlat.PLAT_PRINCIPAL));
        plats.add(new Plat(null, "Méchoui", 120.0, TypePlat.PLAT_PRINCIPAL));
        plats.add(new Plat(null, "Dolma", 60.0, TypePlat.PLAT_PRINCIPAL));
        d.setPlats(plats);

        // Ajouter des desserts
        List<Plat> desserts = new ArrayList<>();
        desserts.add(new Plat(null, "Baklava", 20.0, TypePlat.DESSERT));
        desserts.add(new Plat(null, "Fruit de saison", 15.0, TypePlat.DESSERT));
        desserts.add(new Plat(null, "Gâteau de mariage", 50.0, TypePlat.DESSERT));
        d.setDesserts(desserts);

        // Calculer le total avant d'ajouter
        d.calculerTotal();
        System.out.println("Total calculé : " + d.getTotal() + " TND");
        System.out.println("Détails du calcul :");
        System.out.println("  - Entrées : " + entrees.size() + " plats");
        System.out.println("  - Plats principaux : " + plats.size() + " plats");
        System.out.println("  - Desserts : " + desserts.size() + " plats");
        System.out.println("  - Nombre de serveurs : " + d.getNombreServeurs() + " (50 TND/serveur)");
        System.out.println("  - Réduction : " + d.getReduction() + "%");

        try {
            System.out.println("\nRésultat de l'ajout : " + ser.ajouter(d));
            System.out.println("Dîner ajouté avec succès !");
        } catch (SQLException ex) {
            System.out.println("Erreur lors de l'ajout : " + ex);
        }

        List<Diner> list = null;

        try {
            list = ser.readAll();
        } catch (SQLException ex) {
            System.out.println("Erreur lors de la lecture : " + ex);
        }

        if (list != null && !list.isEmpty()) {
            System.out.println("\n=== Liste de tous les dîners ===");
            list.stream().forEach(System.out::println);

            // Afficher les détails du premier dîner
            Diner premierDiner = list.get(0);
            System.out.println("\n=== Détails du premier dîner ===");
            System.out.println("ID: " + premierDiner.getId());
            System.out.println("User ID: " + premierDiner.getUserId());
            System.out.println("Type: " + premierDiner.getType());
            System.out.println("Nombre de serveurs: " + premierDiner.getNombreServeurs());
            System.out.println("Réduction: " + premierDiner.getReduction() + "%");
            System.out.println("Total: " + premierDiner.getTotal() + " TND");

            System.out.println("\n--- Entrées (" + premierDiner.getEntrees().size() + ") ---");
            premierDiner.getEntrees().forEach(plat ->
                    System.out.println("  - " + plat.getNom() + " : " + plat.getPrix() + " TND")
            );

            System.out.println("\n--- Plats principaux (" + premierDiner.getPlats().size() + ") ---");
            premierDiner.getPlats().forEach(plat ->
                    System.out.println("  - " + plat.getNom() + " : " + plat.getPrix() + " TND")
            );

            System.out.println("\n--- Desserts (" + premierDiner.getDesserts().size() + ") ---");
            premierDiner.getDesserts().forEach(plat ->
                    System.out.println("  - " + plat.getNom() + " : " + plat.getPrix() + " TND")
            );

            // Test de recherche par type
            System.out.println("\n=== Test de recherche par type (MIXTE) ===");
            try {
                List<Diner> dinersMixte = ser.filtrerParType(TypeDiner.MIXTE);
                System.out.println("Nombre de dîners MIXTE trouvés : " + dinersMixte.size());
                dinersMixte.forEach(diner ->
                        System.out.println("  - Dîner ID: " + diner.getId() + ", Total: " + diner.getTotal() + " TND")
                );
            } catch (SQLException ex) {
                System.out.println("Erreur lors de la recherche : " + ex);
            }
        } else {
            System.out.println("Aucun dîner trouvé dans la base de données.");
        }
    }
}
