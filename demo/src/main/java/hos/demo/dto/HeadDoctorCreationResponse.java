package hos.demo.dto;

public class HeadDoctorCreationResponse {
    private String name;
    private String email;
    private int hospital_id;
    private String hospital_name;
    private String password;



    public HeadDoctorCreationResponse(){}

    public HeadDoctorCreationResponse(String name, String email , int hospital_id, String hospital_name, String password){
        this.name=name;
        this.email=email;
        this.hospital_id=hospital_id;
        this.hospital_name=hospital_name;
        this.password=password;
    }



    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }
    public int getHospital_id(){
        return hospital_id;
    }
    public String getHospital_name(){
        return hospital_name;
    }
    public String getPassword(){
        return password;
    }


    public void setName(String name){
        this.name=name;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public void setHospital_id(int hospital_id){
        this.hospital_id=hospital_id;
    }
    public void setHospital_name(String hospital_name){
        this.hospital_name=hospital_name;
    }
    public void setPassword(String password){
        this.password=password;
    }
}
