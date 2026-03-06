package entite;

public class Invite {

    private String id;
    private String userId;
    private String nom;
    private String telephone;
    private String email;
    private StatutInvite statut;
    private int nombreAccompagnants;
    private String notes;

    public Invite() {}

    public Invite(String id, String userId, String nom,
                  String telephone, String email,
                  StatutInvite statut, int nombreAccompagnants,
                  String notes) {
        this.id = id;
        this.userId = userId;
        this.nom = nom;
        this.telephone = telephone;
        this.email = email;
        this.statut = statut;
        this.nombreAccompagnants = nombreAccompagnants;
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

    public StatutInvite getStatut() {
        return statut;
    }

    public void setStatut(StatutInvite statut) {
        this.statut = statut;
    }

    public int getNombreAccompagnants() {
        return nombreAccompagnants;
    }

    public void setNombreAccompagnants(int nombreAccompagnants) {
        this.nombreAccompagnants = nombreAccompagnants;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "Invite{" +
                "id='" + id + '\'' +
                ", userId='" + userId + '\'' +
                ", nom='" + nom + '\'' +
                ", telephone='" + telephone + '\'' +
                ", email='" + email + '\'' +
                ", statut=" + statut +
                ", nombreAccompagnants=" + nombreAccompagnants +
                ", notes='" + notes + '\'' +
                '}';
    }
}
