package brainbridge.model;

public class Resource {

    private int resourceId;
    private String title;
    private String subject;
    private int semester;
    private String resourceType;
    private String description;
    private String filePath;
    private int uploadedBy;

    public Resource() {
    }

    public Resource(int resourceId, String title, String subject, int semester,
                    String resourceType, String description,
                    String filePath, int uploadedBy) {
        this.resourceId = resourceId;
        this.title = title;
        this.subject = subject;
        this.semester = semester;
        this.resourceType = resourceType;
        this.description = description;
        this.filePath = filePath;
        this.uploadedBy = uploadedBy;
    }

    public int getResourceId() {
        return resourceId;
    }

    public void setResourceId(int resourceId) {
        this.resourceId = resourceId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public String getResourceType() {
        return resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public int getUploadedBy() {
        return uploadedBy;
    }

    public void setUploadedBy(int uploadedBy) {
        this.uploadedBy = uploadedBy;
    }

    @Override
    public String toString() {
        return "Resource{" +
                "resourceId=" + resourceId +
                ", title='" + title + '\'' +
                ", subject='" + subject + '\'' +
                ", semester=" + semester +
                ", resourceType='" + resourceType + '\'' +
                ", description='" + description + '\'' +
                ", filePath='" + filePath + '\'' +
                ", uploadedBy=" + uploadedBy +
                '}';
    }
}