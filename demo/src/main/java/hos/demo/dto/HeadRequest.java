package hos.demo.dto;

public class HeadRequest {

    private String name;
    private String email;
    private int hospital_id;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getHospital_id() { return hospital_id; }
    public void setHospital_id(int hospital_id) { this.hospital_id = hospital_id; }
}
