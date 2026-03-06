
package entite;

public class Prestataire {

    private String id;
    private String nom;
    private TypeService typeService;
    private String telephone;
    private double prix;

    public Prestataire() {}

    public Prestataire(String id, String nom, TypeService typeService, String telephone, double prix) {
        this.id = id;
        this.nom = nom;
        this.typeService = typeService;
        this.telephone = telephone;
        this.prix = prix;
    }

    // Getters & Setters
}
