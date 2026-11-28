package inventory.models;

import java.sql.Timestamp;

import inventory.utils.Time;

public class Agence {
    private int id;
    private String nameAgence, location, description;

    private Users ownerUser;
    private Timestamp createdAgence;
    private Timestamp createdAt;

    public void setNameAgence(String agence) { this.nameAgence = agence; }
    public void setLocation(String location) { this.location = location; }
    public void setDescription(String desc) { this.description = desc; }
    public void setCreatedAt(Timestamp date) { this.createdAt = date; }
    public void setCreatedAgence(Timestamp date) { this.createdAgence = date; }
    public void setOwnerUser(Users owner) { this.ownerUser = owner; }

    public int getId() { return id; }
    public String getNameAgence() { return nameAgence; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }
    public Users getOwnerUser() { return ownerUser; }
    public Timestamp getCreatedAgence() { return createdAgence; }
    public Timestamp getCreatedAt() { return createdAt; }

    public Agence() {}
    public Agence(String name, String location, String Description, Users owner, Timestamp createdAgence) {
        this.setNameAgence(name);
        this.setLocation(location);
        this.setDescription(Description);
        this.setOwnerUser(owner);
        this.setCreatedAgence(createdAgence);
        this.setCreatedAt(new Time().getCurrentDate());
    }
}
