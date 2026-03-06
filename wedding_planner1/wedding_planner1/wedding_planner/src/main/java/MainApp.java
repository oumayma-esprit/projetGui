package main;

import entite.Diner;
import entite.Evenement;
import entite.Invite;
import entite.Plat;
import entite.Prestataire;
import entite.StatutInvite;
import entite.TypeDiner;
import entite.TypeEvenement;
import entite.TypePlat;
import entite.TypePrestataire;
import service.DinerService;
import service.EvenementService;
import service.InviteService;
import service.PrestataireService;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("=== TEST COMPLET CRUD ÉVÉNEMENTS ===\n");
        testerCRUDEvenements();

        System.out.println("\n\n=== TEST COMPLET CRUD DÎNERS ===\n");
        testerCRUDDiners();

        System.out.println("\n\n=== TEST COMPLET CRUD INVITÉS ===\n");
        testerCRUDInvites();

        System.out.println("\n\n=== TEST COMPLET CRUD PRESTATAIRES ===\n");
        testerCRUDPrestataires();
    }

    private static void testerCRUDEvenements() {
        EvenementService ser = new EvenementService();

        System.out.println("=== 1. AFFICHER TOUS LES ÉVÉNEMENTS ===");
        try {
            List<Evenement> evenements = ser.readAll();
            if (!evenements.isEmpty()) {
                System.out.println("Nombre d'événements : " + evenements.size());
                evenements.forEach(System.out::println);
            } else {
                System.out.println("Aucun événement.");
            }
        } catch (SQLException ex) {
            System.out.println("Erreur : " + ex.getMessage());
        }

        System.out.println("\n=== 2. AJOUTER UN NOUVEL ÉVÉNEMENT ===");
        String nouveauId = UUID.randomUUID().toString();
        Evenement nouvelEvenement = new Evenement(
                nouveauId,
                "USER_UUID_123",
                TypeEvenement.HENNA,
                "Maison de la famille",
                LocalDateTime.now().plusDays(7),
                2000,
                "Cérémonie du Henna"
        );
        try {
            boolean ajoute = ser.ajouter(nouvelEvenement);
            System.out.println("Ajout réussi : " + ajoute);
        } catch (SQLException ex) {
            System.out.println("Erreur ajout : " + ex.getMessage());
        }

        System.out.println("\n=== 3. MODIFIER L'ÉVÉNEMENT ===");
        try {
            // Récupérer l'événement ajouté
            Evenement aModifier = ser.findById(nouveauId);
            if (aModifier != null) {
                System.out.println("Avant modification : " + aModifier);
                aModifier.setLieu("Nouveau lieu modifié");
                aModifier.setCout(2500);
                aModifier.setNotes("Cérémonie modifiée");
                ser.modifier(aModifier);
                System.out.println("Après modification : " + aModifier);
            } else {
                System.out.println("Événement non trouvé pour modification.");
            }
        } catch (SQLException ex) {
            System.out.println("Erreur modification : " + ex.getMessage());
        }

        System.out.println("\n=== 4. SUPPRIMER L'ÉVÉNEMENT ===");
        try {
            boolean supprime = ser.supprimer(nouveauId);
            System.out.println("Suppression réussi : " + supprime);
        } catch (SQLException ex) {
            System.out.println("Erreur suppression : " + ex.getMessage());
        }

        System.out.println("\n=== 5. RECHERCHER PAR TYPE ===");
        try {
            List<Evenement> mariages = ser.filtrerParType(TypeEvenement.MARIAGE);
            System.out.println("Nombre de mariages : " + mariages.size());
            mariages.forEach(e -> System.out.println("  - " + e.getLieu() + " (" + e.getDate() + ")"));
        } catch (SQLException ex) {
            System.out.println("Erreur recherche : " + ex.getMessage());
        }
    }

    private static void testerCRUDDiners() {
        DinerService ser = new DinerService();

        System.out.println("=== 1. AFFICHER TOUS LES DÎNERS ===");
        try {
            List<Diner> diners = ser.readAll();
            if (!diners.isEmpty()) {
                System.out.println("Nombre de dîners : " + diners.size());
                diners.forEach(d ->
                        System.out.println("  - ID: " + d.getId() + ", Type: " + d.getType() + ", Total: " + d.getTotal() + " TND")
                );
            } else {
                System.out.println("Aucun dîner.");
            }
        } catch (SQLException ex) {
            System.out.println("Erreur : " + ex.getMessage());
        }

        System.out.println("\n=== 2. AJOUTER UN NOUVEAU DÎNER ===");
        Diner nouveauDiner = new Diner();
        String dinerId = UUID.randomUUID().toString();
        nouveauDiner.setId(dinerId);
        nouveauDiner.setUserId("USER_UUID_456");
        nouveauDiner.setType(TypeDiner.TRADITIONNEL);
        nouveauDiner.setNombreServeurs(3);
        nouveauDiner.setReduction(5.0);

        List<Plat> entrees = new ArrayList<>();
        entrees.add(new Plat(UUID.randomUUID().toString(), "Salade Mechouia", 30.0, TypePlat.ENTREE));
        entrees.add(new Plat(UUID.randomUUID().toString(), "Brik au thon", 35.0, TypePlat.ENTREE));
        nouveauDiner.setEntrees(entrees);

        List<Plat> plats = new ArrayList<>();
        plats.add(new Plat(UUID.randomUUID().toString(), "Couscous aux légumes", 70.0, TypePlat.PLAT_PRINCIPAL));
        nouveauDiner.setPlats(plats);

        List<Plat> desserts = new ArrayList<>();
        desserts.add(new Plat(UUID.randomUUID().toString(), "Makroudh", 25.0, TypePlat.DESSERT));
        nouveauDiner.setDesserts(desserts);

        nouveauDiner.calculerTotal();
        System.out.println("Total calculé : " + nouveauDiner.getTotal() + " TND");

        try {
            boolean ajoute = ser.ajouter(nouveauDiner);
            System.out.println("Ajout réussi : " + ajoute);
        } catch (SQLException ex) {
            System.out.println("Erreur ajout : " + ex.getMessage());
        }

        System.out.println("\n=== 3. MODIFIER LE DÎNER ===");
        try {
            Diner aModifier = ser.findById(dinerId);
            if (aModifier != null) {
                System.out.println("Avant modification : " + aModifier);
                aModifier.setType(TypeDiner.MODERNE);
                aModifier.setReduction(15.0);
                aModifier.setNombreServeurs(4);
                // Ajouter un nouveau plat
                aModifier.getDesserts().add(new Plat(UUID.randomUUID().toString(), "Glace", 20.0, TypePlat.DESSERT));
                aModifier.calculerTotal();
                ser.modifier(aModifier);
                System.out.println("Après modification : " + aModifier);
            } else {
                System.out.println("Dîner non trouvé pour modification.");
            }
        } catch (SQLException ex) {
            System.out.println("Erreur modification : " + ex.getMessage());
        }

        System.out.println("\n=== 4. RECHERCHER PAR TYPE ===");
        try {
            List<Diner> traditionnels = ser.filtrerParType(TypeDiner.TRADITIONNEL);
            System.out.println("Dîners traditionnels : " + traditionnels.size());
        } catch (SQLException ex) {
            System.out.println("Erreur recherche : " + ex.getMessage());
        }

        System.out.println("\n=== 5. SUPPRIMER LE DÎNER ===");
        try {
            boolean supprime = ser.supprimer(dinerId);
            System.out.println("Suppression réussi : " + supprime);
        } catch (SQLException ex) {
            System.out.println("Erreur suppression : " + ex.getMessage());
        }
    }

    private static void testerCRUDInvites() {
        InviteService ser = new InviteService();

        System.out.println("=== 1. AFFICHER TOUS LES INVITÉS ===");
        try {
            List<Invite> invites = ser.readAll();
            if (!invites.isEmpty()) {
                System.out.println("Nombre d'invités : " + invites.size());
                invites.forEach(i ->
                        System.out.println("  - " + i.getNom() + " (" + i.getStatut() + ")")
                );
            } else {
                System.out.println("Aucun invité.");
            }
        } catch (SQLException ex) {
            System.out.println("Erreur : " + ex.getMessage());
        }

        System.out.println("\n=== 2. AJOUTER UN NOUVEL INVITÉ ===");
        String nouvelInviteId = UUID.randomUUID().toString();
        Invite nouvelInvite = new Invite(
                nouvelInviteId,
                "USER_UUID_789",
                "Karim Ben Ammar",
                "98765432",
                "karim@example.com",
                StatutInvite.INVITE,
                0,
                "Nouvel invité test"
        );
        try {
            boolean ajoute = ser.ajouter(nouvelInvite);
            System.out.println("Ajout réussi : " + ajoute);
        } catch (SQLException ex) {
            System.out.println("Erreur ajout : " + ex.getMessage());
        }

        System.out.println("\n=== 3. MODIFIER L'INVITÉ ===");
        try {
            Invite aModifier = new Invite();
            aModifier.setId(nouvelInviteId);
            aModifier.setUserId("USER_UUID_789");
            aModifier.setNom("Karim Ben Ammar MODIFIÉ");
            aModifier.setTelephone("99999999");
            aModifier.setEmail("karim.modifie@example.com");
            aModifier.setStatut(StatutInvite.CONFIRME);
            aModifier.setNombreAccompagnants(2);
            aModifier.setNotes("Invité confirmé avec 2 accompagnants");

            ser.modifier(aModifier);
            System.out.println("Modification réussie");

            // Afficher l'invité modifié
            Invite modifie = ser.readAll().stream()
                    .filter(i -> i.getId().equals(nouvelInviteId))
                    .findFirst()
                    .orElse(null);
            if (modifie != null) {
                System.out.println("Après modification : " + modifie.getNom() +
                        ", Statut: " + modifie.getStatut() +
                        ", Accompagnants: " + modifie.getNombreAccompagnants());
            }
        } catch (SQLException ex) {
            System.out.println("Erreur modification : " + ex.getMessage());
        }

        System.out.println("\n=== 4. RECHERCHER PAR STATUT ===");
        try {
            List<Invite> confirmes = ser.filtrerParStatut(StatutInvite.CONFIRME);
            System.out.println("Invités confirmés : " + confirmes.size());
            confirmes.forEach(i ->
                    System.out.println("  - " + i.getNom() + " (" + i.getTelephone() + ")")
            );
        } catch (SQLException ex) {
            System.out.println("Erreur recherche : " + ex.getMessage());
        }

        System.out.println("\n=== 5. SUPPRIMER L'INVITÉ ===");
        try {
            boolean supprime = ser.supprimer(nouvelInviteId);
            System.out.println("Suppression réussi : " + supprime);
        } catch (SQLException ex) {
            System.out.println("Erreur suppression : " + ex.getMessage());
        }
    }

    private static void testerCRUDPrestataires() {
        PrestataireService ser = new PrestataireService();

        System.out.println("=== 1. AFFICHER TOUS LES PRESTATAIRES ===");
        try {
            List<Prestataire> prestataires = ser.readAll();
            if (!prestataires.isEmpty()) {
                System.out.println("Nombre de prestataires : " + prestataires.size());
                prestataires.forEach(p ->
                        System.out.println("  - " + p.getNom() + " (" + p.getType() + ") - " + p.getPrix() + " TND")
                );
            } else {
                System.out.println("Aucun prestataire.");
            }
        } catch (SQLException ex) {
            System.out.println("Erreur : " + ex.getMessage());
        }

        System.out.println("\n=== 2. AJOUTER UN NOUVEAU PRESTATAIRE ===");
        String nouveauPrestId = UUID.randomUUID().toString();
        Prestataire nouveauPrest = new Prestataire(
                nouveauPrestId,
                "USER_UUID_999",
                TypePrestataire.DJ,
                "DJ Music Pro",
                "55555555",
                "dj@musicpro.tn",
                "Tunis centre",
                1200.0,
                "DJ spécialisé mariages"
        );
        try {
            boolean ajoute = ser.ajouter(nouveauPrest);
            System.out.println("Ajout réussi : " + ajoute);
        } catch (SQLException ex) {
            System.out.println("Erreur ajout : " + ex.getMessage());
        }

        System.out.println("\n=== 3. MODIFIER LE PRESTATAIRE ===");
        try {
            // Récupérer le prestataire
            List<Prestataire> tous = ser.readAll();
            Prestataire aModifier = tous.stream()
                    .filter(p -> p.getId().equals(nouveauPrestId))
                    .findFirst()
                    .orElse(null);

            if (aModifier != null) {
                System.out.println("Avant modification : " + aModifier.getNom() +
                        ", Prix: " + aModifier.getPrix());
                aModifier.setNom("DJ Music Pro MODIFIÉ");
                aModifier.setPrix(1500.0);
                aModifier.setNotes("DJ premium pour mariages de luxe");
                ser.modifier(aModifier);
                System.out.println("Après modification : " + aModifier.getNom() +
                        ", Prix: " + aModifier.getPrix());
            } else {
                System.out.println("Prestataire non trouvé pour modification.");
            }
        } catch (SQLException ex) {
            System.out.println("Erreur modification : " + ex.getMessage());
        }

        System.out.println("\n=== 4. RECHERCHER PAR TYPE ET PRIX ===");
        try {
            List<Prestataire> resultats = ser.rechercher(TypePrestataire.DJ, null, 2000.0);
            System.out.println("DJs avec prix <= 2000 TND : " + resultats.size());
            resultats.forEach(p ->
                    System.out.println("  - " + p.getNom() + " : " + p.getPrix() + " TND")
            );
        } catch (SQLException ex) {
            System.out.println("Erreur recherche : " + ex.getMessage());
        }

        System.out.println("\n=== 5. SUPPRIMER LE PRESTATAIRE ===");
        try {
            boolean supprime = ser.supprimer(nouveauPrestId);
            System.out.println("Suppression réussi : " + supprime);
        } catch (SQLException ex) {
            System.out.println("Erreur suppression : " + ex.getMessage());
        }
    }
}