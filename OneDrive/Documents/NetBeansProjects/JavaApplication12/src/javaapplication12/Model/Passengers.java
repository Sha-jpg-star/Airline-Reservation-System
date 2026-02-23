package javaapplication12.Model;

public class Passengers {

    private String pid;
    private String passportNo;
    private String name;
    private String email;
    private String phone;

    // Parameterized constructor
    public Passengers(String pid, String passportNo, String name, String email, String phone) {
        this.pid = pid;
        this.passportNo = passportNo;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // Getters & Setters
    public String getPid() { return pid; }
    public String getPassportNo() { return passportNo; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    public void setPid(String pid) { this.pid = pid; }
    public void setPassportNo(String passportNo) { this.passportNo = passportNo; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
}


