package brainbridge.dao;

import brainbridge.model.Resource;

import java.util.List;

public interface ResourceDAO {

    boolean uploadResource(Resource resource);

    List<Resource> viewResources();

    List<Resource> searchBySubject(String subject);

    boolean deleteResource(int resourceId);

}