package hos.demo.model;

import jakarta.persistence.*;


@Entity
@Table(name="users")
public class User {
    

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)

    private int id;
    private String role;
    private String name;


    @Column(unique=true)
    private String email;
    private String password;
    private int head_id;
    private int hospital_id;
    private int doctor_id; 
    private int patient_id;

    // ✅ REQUIRED by Jackson
    public User() {}

    public int getDoctor_id() {
        return doctor_id;
    }

    public void setDoctor_id(int doctor_id) {
        this.doctor_id = doctor_id;
    }

    public int getPatient_id() {
        return patient_id;
    }

    public void setPatient_id(int patient_id) {
        this.patient_id = patient_id;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public int getHead_id() { return head_id; }
    public void setHead_id(int head_id) { this.head_id = head_id; }

    public int getHospital_id() { return hospital_id; }
    public void setHospital_id(int hospital_id) { this.hospital_id = hospital_id; }
}
