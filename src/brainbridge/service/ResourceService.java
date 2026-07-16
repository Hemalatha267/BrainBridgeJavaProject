package brainbridge.service;

import brainbridge.dao.ResourceDAO;
import brainbridge.dao.ResourceDAOImpl;
import brainbridge.model.Resource;

import java.util.List;

public class ResourceService {

    private ResourceDAO resourceDAO = new ResourceDAOImpl();

    public boolean uploadResource(Resource resource) {
        return resourceDAO.uploadResource(resource);
    }

    public List<Resource> viewResources() {
        return resourceDAO.viewResources();
    }

    public List<Resource> searchBySubject(String subject) {
        return resourceDAO.searchBySubject(subject);
    }

    public boolean deleteResource(int resourceId) {
        return resourceDAO.deleteResource(resourceId);
    }
}