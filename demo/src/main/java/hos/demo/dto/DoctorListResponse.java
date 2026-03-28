package hos.demo.dto;

public class DoctorListResponse {

    private int doctor_id;
    private String name;
    private String email;
    private String password;
    private int hospital_id;
    private String hospital_name;
    private String phone;
    private String specilization;
    private int year_experience;
    private String education;
    private int fees;

    // Default Constructor
    public DoctorListResponse() {}

    // Full Parameterized Constructor
    public DoctorListResponse(
            int doctor_id,
            String name,
            String email,
            String password,
            int hospital_id,
            String hospital_name,
            String phone,
            String specilization,
            int year_experience,
            String education,
            int fees) {

        this.doctor_id = doctor_id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.hospital_id = hospital_id;
        this.hospital_name = hospital_name;
        this.phone = phone;
        this.specilization = specilization;
        this.year_experience = year_experience;
        this.education = education;
        this.fees = fees;
    }

    // doctor_id
    public int getDoctor_id() {
        return doctor_id;
    }

    public void setDoctor_id(int doctor_id) {
        this.doctor_id = doctor_id;
    }

    // name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // password
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // hospital_id
    public int getHospital_id() {
        return hospital_id;
    }

    public void setHospital_id(int hospital_id) {
        this.hospital_id = hospital_id;
    }

    // hospital_name
    public String getHospital_name() {
        return hospital_name;
    }

    public void setHospital_name(String hospital_name) {
        this.hospital_name = hospital_name;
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
