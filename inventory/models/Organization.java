package inventory.models;

import java.sql.Timestamp;

import inventory.feature.annotation.FormIgnore;
import inventory.utils.Time;

public class Organization {
    @FormIgnore
    private int id;
    private String nameOrganization, location, description;

    private Users ownerUser;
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
    public Organization(String name, String location, String Description, Users owner, Timestamp createdOrganization) {
        this.setNameOrganization(name);
        this.setLocation(location);
        this.setDescription(Description);
        this.setOwnerUser(owner);
        this.setCreatedOrganization(createdOrganization);
        this.setCreatedAt(new Time().getCurrentDate());
    }
}
