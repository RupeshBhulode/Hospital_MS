package hos.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name="doctors")
public class Doctor {
    
    @Id 
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int doctor_id;
    private int hospital_id;
    private String name;

    @Column(unique=true)
    private String email;
    private String phone;
    private String specilization;
    private int year_experience;
    private String education;
    private int fees;

    public int getHospital_id(){
        return hospital_id;
    }

    public void setHospital_id(int hospital_id){
        this.hospital_id=hospital_id;
    }

    public int getDoctor_id() {
        return doctor_id;
    }

    public void setDoctor_id(int doctor_id) {
        this.doctor_id = doctor_id;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getSpecilization() {
        return specilization;
    }

    public void setSpecilization(String specilization) {
        this.specilization = specilization;
    }


    public int getYear_experience() {
        return year_experience;
    }

    public void setYear_experience(int year_experience) {
        this.year_experience = year_experience;
    }


    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

 
    public int getFees() {
        return fees;
    }

    public void setFees(int fees) {
        this.fees = fees;
    }
}
