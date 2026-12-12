package inventory.models;

import java.sql.Timestamp;

import inventory.feature.annotation.FieldDisplayIgnore;
import inventory.feature.annotation.FieldTextarea;
import inventory.feature.annotation.FormIgnore;
import inventory.feature.annotation.FormLabel;
import inventory.utils.Time;
import inventory.feature.applicationService.Session;

public class Organization {
    @FormIgnore
    @FieldDisplayIgnore 
    private int id;
    @FormLabel("Nom de l'organisation")
    private String nameOrganization;
    @FormLabel("Adresse")
    private String location;
    @FieldTextarea
    private String description;

    private Users ownerUser;
    @FormLabel("Date de fondation de l'organisation")
    private Timestamp createdOrganization;
    @FormIgnore
    private Timestamp createdAt;

    public void setNameOrganization(String agence) { this.nameOrganization = agence; }
    public void setLocation(String location) { this.location = location; }
    public void setDescription(String desc) { this.description = desc; }
    public void setCreatedAt(Timestamp date) { this.createdAt = date; }
    public void setCreatedOrganization(Timestamp date) { this.createdOrganization = date; }
    public void setOwnerUser(Users owner) { this.ownerUser = owner; }

    public int getId() { return id; }
    public String getNameOrganization() { return nameOrganization; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }
    public Users getOwnerUser() { return ownerUser; }
    public Timestamp getCreatedOrganization() { return createdOrganization; }
    public Timestamp getCreatedAt() { return createdAt; }

    public Organization() {}
    public Organization(String name, String location, String Description, Users owner, Timestamp createdOrganization) throws Exception {
        this.setNameOrganization(name);
        this.setLocation(location);
        this.setDescription(Description);
        if (owner == null) {
            this.setOwnerUser(new Session().getCurrentUser());
        }
        if (owner == null && new Session().getCurrentUser() == null) {
            throw new Exception("Il faut vous connecter à un compte");
        }
        else {
            this.setOwnerUser(owner);
        }
        this.setCreatedOrganization(createdOrganization);
        this.setCreatedAt(new Time().getCurrentDate());
    }

    @Override
    public String toString() {
        return nameOrganization != null ? nameOrganization : "";
    }
}
