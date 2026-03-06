package entite;

import java.util.ArrayList;
import java.util.List;

public class Diner {
    private String id;
    private String userId;
    private TypeDiner type;
    private List<Plat> entrees;
    private List<Plat> plats;
    private List<Plat> desserts;
    private int nombreServeurs;
    private double reduction; // 0-100
    private double total; // Calculé automatiquement

    public Diner() {
        this.entrees = new ArrayList<>();
        this.plats = new ArrayList<>();
        this.desserts = new ArrayList<>();
    }

    public Diner(String id, String userId, TypeDiner type,
                 List<Plat> entrees, List<Plat> plats, List<Plat> desserts,
                 int nombreServeurs, double reduction, double total) {
        this.id = id;
        this.userId = userId;
        this.type = type;
        this.entrees = entrees != null ? entrees : new ArrayList<>();
        this.plats = plats != null ? plats : new ArrayList<>();
        this.desserts = desserts != null ? desserts : new ArrayList<>();
        this.nombreServeurs = nombreServeurs;
        this.reduction = reduction;
        this.total = total;
    }

    // Méthode pour calculer le total
    public void calculerTotal() {
        double sommePlats = 0.0;
        
        // Somme des entrées
        for (Plat entree : entrees) {
            sommePlats += entree.getPrix();
        }
        
        // Somme des plats principaux
        for (Plat plat : plats) {
            sommePlats += plat.getPrix();
        }
        
        // Somme des desserts
        for (Plat dessert : desserts) {
            sommePlats += dessert.getPrix();
        }
        
        // Coût des serveurs (50 TND par serveur)
        double coutServeurs = nombreServeurs * 50.0;
        
        // Total = (Somme des plats + Coût serveurs) × (1 - Réduction/100)
        this.total = (sommePlats + coutServeurs) * (1 - reduction / 100.0);
    }

    // Getters et Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public TypeDiner getType() {
        return type;
    }

    public void setType(TypeDiner type) {
        this.type = type;
    }

    public List<Plat> getEntrees() {
        return entrees;
    }

    public void setEntrees(List<Plat> entrees) {
        this.entrees = entrees != null ? entrees : new ArrayList<>();
    }

    public List<Plat> getPlats() {
        return plats;
    }

    public void setPlats(List<Plat> plats) {
        this.plats = plats != null ? plats : new ArrayList<>();
    }

    public List<Plat> getDesserts() {
        return desserts;
    }

    public void setDesserts(List<Plat> desserts) {
        this.desserts = desserts != null ? desserts : new ArrayList<>();
    }

    public int getNombreServeurs() {
        return nombreServeurs;
    }

    public void setNombreServeurs(int nombreServeurs) {
        this.nombreServeurs = nombreServeurs;
    }

    public double getReduction() {
        return reduction;
    }

    public void setReduction(double reduction) {
        this.reduction = reduction;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "Diner{" +
                "id='" + id + '\'' +
                ", userId='" + userId + '\'' +
                ", type=" + type +
                ", nombreServeurs=" + nombreServeurs +
                ", reduction=" + reduction +
                ", total=" + total +
                ", entrees=" + entrees.size() + " plats" +
                ", plats=" + plats.size() + " plats" +
                ", desserts=" + desserts.size() + " plats" +
                '}';
    }
}

