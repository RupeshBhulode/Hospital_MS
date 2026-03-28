package hos.demo.dto;

public class DoctorRequest {
    
   
    private String name;
    private String email;
    private String phone;
    private String specilization;
    private int year_experience;
    private String education;
    private int fees;

  

   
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
