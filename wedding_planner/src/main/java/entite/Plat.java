package entite;

public class Plat {
    private String id;
    private String nom;
    private double prix;
    private TypePlat type; // ENTREE, PLAT_PRINCIPAL, DESSERT

    public Plat() {}

    public Plat(String id, String nom, double prix, TypePlat type) {
        this.id = id;
        this.nom = nom;
        this.prix = prix;
        this.type = type;
    }

    // Getters et Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public TypePlat getType() {
        return type;
    }

    public void setType(TypePlat type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Plat{" +
                "id='" + id + '\'' +
                ", nom='" + nom + '\'' +
                ", prix=" + prix +
                ", type=" + type +
                '}';
    }
}

