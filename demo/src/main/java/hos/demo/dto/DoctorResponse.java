package hos.demo.dto;

public class DoctorResponse {
    
   
    private String name;
    private String email;
     private String phone;
    private String specilization;
    private int year_experience;
    private String education;
    private int fees;
    

    public DoctorResponse(){}

    public DoctorResponse( String name, String email,String phone,
            String specilization,
            int year_experience,
            String education,
            int fees){
       
        this.name=name;
        this.email=email;
        this.phone = phone;
        this.specilization = specilization;
        this.year_experience = year_experience;
        this.education = education;
        this.fees = fees;
    }


    

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

   

    public void setName(String name){
        this.name=name;
    }

    public void setEmail(String email){
        this.email=email;
    }


    // phone
    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // specialization
    public String getSpecilization() {
        return specilization;
    }

    public void setSpecilization(String specilization) {
        this.specilization = specilization;
    }

    // experience
    public int getYear_experience() {
        return year_experience;
    }

    public void setYear_experience(int year_experience) {
        this.year_experience = year_experience;
    }

    // education
    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    // fees
    public int getFees() {
        return fees;
    }

    public void setFees(int fees) {
        this.fees = fees;
    }


}
