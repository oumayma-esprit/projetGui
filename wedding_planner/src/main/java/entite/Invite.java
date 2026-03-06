package entite;

public class Invite {

    private String id;
    private String nom;
    private String prenom;
    private String telephone;
    private String email;
    private String evenementId;

    public Invite() {}

    public Invite(String id, String nom, String prenom, String telephone, String email, String evenementId) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.email = email;
        this.evenementId = evenementId;
    }

    // Getters & Setters
}
