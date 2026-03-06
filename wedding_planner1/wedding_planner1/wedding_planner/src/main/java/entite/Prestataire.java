package entite;

public class Prestataire {

    private String id;
    private String userId;
    private TypePrestataire type;
    private String nom;
    private String telephone;
    private String email;
    private String adresse;
    private double prix;
    private String notes;

    public Prestataire() {}

    public Prestataire(String id, String userId, TypePrestataire type,
                       String nom, String telephone, String email,
                       String adresse, double prix, String notes) {
        this.id = id;
        this.userId = userId;
        this.type = type;
        this.nom = nom;
        this.telephone = telephone;
        this.email = email;
        this.adresse = adresse;
        this.prix = prix;
        this.notes = notes;
    }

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

    public TypePrestataire getType() {
        return type;
    }

    public void setType(TypePrestataire type) {
        this.type = type;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "Prestataire{" +
                "id='" + id + '\'' +
                ", userId='" + userId + '\'' +
                ", type=" + type +
                ", nom='" + nom + '\'' +
                ", telephone='" + telephone + '\'' +
                ", email='" + email + '\'' +
                ", adresse='" + adresse + '\'' +
                ", prix=" + prix +
                ", notes='" + notes + '\'' +
                '}';
    }
}
