package brainbridge.model;

public class User {

    private int userId;
    private String name;
    private String email;
    private String password;
    private String rollNo;
    private String department;
    private int semester;
    private String role;

    public User() {
    }

    public User(int userId, String name, String email, String password,
                String rollNo, String department, int semester, String role) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.rollNo = rollNo;
        this.department = department;
        this.semester = semester;
        this.role = role;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", rollNo='" + rollNo + '\'' +
                ", department='" + department + '\'' +
                ", semester=" + semester +
                ", role='" + role + '\'' +
                '}';
    }
}