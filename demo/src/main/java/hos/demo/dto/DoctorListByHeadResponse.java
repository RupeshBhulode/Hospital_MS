package hos.demo.dto;

public class DoctorListByHeadResponse {
    private int doctor_id;
    private String email;
    private String name;
    private String hospital_name;
    private String specialization;

    public DoctorListByHeadResponse() {
    }

    public DoctorListByHeadResponse(int doctor_id, String email, String name, String hospital_name, String specialization){
           this.doctor_id=doctor_id;
           this.email=email;
           this.name=name;
           this.hospital_name=hospital_name;
           this.specialization=specialization;
    }


    public String getHospital_name(){
        return hospital_name;
    }

    public void setHospital_name(String hospital_name){
        this.hospital_name=hospital_name;
    }

    public String getSpecilization(){
        return specialization;
    }

    public void setSpecilization(String specialization){
        this.specialization=specialization;
    }

    public int getDoctor_id(){
        return doctor_id;
    }

    public String getEmail(){
        return email;
    }

    public String getName(){
        return name;
    }


    public void setDoctor_id(int doctor_id){
        this.doctor_id=doctor_id;
    }

    public void setEmail(String email){
        this.email=email;
    }

    public void setName(String name){
        this.name=name;
    }
}
