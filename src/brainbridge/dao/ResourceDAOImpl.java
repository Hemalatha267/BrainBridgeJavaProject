package brainbridge.dao;

import brainbridge.model.Resource;
import brainbridge.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ResourceDAOImpl implements ResourceDAO {

    @Override
    public boolean uploadResource(Resource resource) {

        String sql = "INSERT INTO resources(title,subject,semester,resource_type,description,file_path,uploaded_by) VALUES(?,?,?,?,?,?,?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, resource.getTitle());
            ps.setString(2, resource.getSubject());
            ps.setInt(3, resource.getSemester());
            ps.setString(4, resource.getResourceType());
            ps.setString(5, resource.getDescription());
            ps.setString(6, resource.getFilePath());
            ps.setInt(7, resource.getUploadedBy());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public List<Resource> viewResources() {

        List<Resource> resourceList = new ArrayList<>();

        String sql = "SELECT * FROM resources";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Resource resource = new Resource();

                resource.setResourceId(rs.getInt("resource_id"));
                resource.setTitle(rs.getString("title"));
                resource.setSubject(rs.getString("subject"));
                resource.setSemester(rs.getInt("semester"));
                resource.setResourceType(rs.getString("resource_type"));
                resource.setDescription(rs.getString("description"));
                resource.setFilePath(rs.getString("file_path"));
                resource.setUploadedBy(rs.getInt("uploaded_by"));

                resourceList.add(resource);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return resourceList;
    }

    @Override
    public List<Resource> searchBySubject(String subject) {

        List<Resource> resourceList = new ArrayList<>();

        String sql = "SELECT * FROM resources WHERE subject=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, subject);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Resource resource = new Resource();

                resource.setResourceId(rs.getInt("resource_id"));
                resource.setTitle(rs.getString("title"));
                resource.setSubject(rs.getString("subject"));
                resource.setSemester(rs.getInt("semester"));
                resource.setResourceType(rs.getString("resource_type"));
                resource.setDescription(rs.getString("description"));
                resource.setFilePath(rs.getString("file_path"));
                resource.setUploadedBy(rs.getInt("uploaded_by"));

                resourceList.add(resource);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return resourceList;
    }

    @Override
    public boolean deleteResource(int resourceId) {

        String sql = "DELETE FROM resources WHERE resource_id=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, resourceId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}