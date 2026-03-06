package entite;

import java.time.LocalDateTime;

public class Evenement {

    private String id;
    private String userId;
    private TypeEvenement type;
    private String lieu;
    private LocalDateTime date;
    private double cout;
    private String notes;
    private String description;

    public Evenement() {}

    public Evenement(String id, String userId, TypeEvenement type,
                     String lieu, LocalDateTime date,
                     double cout, String notes) {
        this.id = id;
        this.userId = userId;
        this.type = type;
        this.lieu = lieu;
        this.date = date;
        this.cout = cout;
        this.notes = notes;
    }

    // Getter et Setter pour id
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    // Getter et Setter pour userId
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    // Getter et Setter pour type
    public TypeEvenement getType() {
        return type;
    }

    public void setType(TypeEvenement type) {
        this.type = type;
    }

    // Getter et Setter pour description
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Getter et Setter pour lieu
    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    // Getter et Setter pour date
    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    // Getter et Setter pour cout
    public double getCout() {
        return cout;
    }

    public void setCout(double cout) {
        this.cout = cout;
    }

    // Getter et Setter pour notes
    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "Evenement{" +
                "id='" + id + '\'' +
                ", userId='" + userId + '\'' +
                ", type=" + type +
                ", lieu='" + lieu + '\'' +
                ", date=" + date +
                ", cout=" + cout +
                ", notes='" + notes + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
