package hos.demo.model;

import java.time.LocalDateTime;
import jakarta.persistence.*;


@Entity
@Table(name="patients")
public class Patient {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int patient_id;
    private String name;

    @Column(unique=true)
    private String email;
    private int age;
    private String phone;
    private LocalDateTime createdAt;
    private String gender;
    private String blood_group;
    private String address;

    public Patient() {

    }

    public String getGender(){
        return gender;
    } 

    public void setGender(String gender){
        this.gender=gender;
    }

    public String getBlood_group(){
        return blood_group;
    }

    public void setBlood_group(String blood_group){
        this.blood_group=blood_group;
    }

    public String getAddress(){
        return address;
    }

    public void setAddress(String address){
        this.address=address;
    }

    public int getPatient_id() {
        return patient_id;
    }

    public void setPatient_id(int patient_id) {
        this.patient_id = patient_id;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    public void setCreated_at(LocalDateTime createdAt){
        this.createdAt=createdAt;
    }
}
