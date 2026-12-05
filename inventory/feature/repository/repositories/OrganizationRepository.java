package inventory.feature.repository.repositories;

import java.util.List;

import inventory.feature.applicationService.Session;
import inventory.feature.repository.dao.GenericMethodDAO;
import inventory.models.Organization;

public class OrganizationRepository extends GenericMethodDAO<Organization> {
    public Organization getCurrentOrganization() {
        List<Organization> result = findWithFilter(new Organization(), "WHERE id_owner_user= '"+ new Session().getCurrentUserId() +"' ORDER BY id" );
        if (result.isEmpty() || result == null) {
            return null;
        }
        return result.get(0);
    }
}
