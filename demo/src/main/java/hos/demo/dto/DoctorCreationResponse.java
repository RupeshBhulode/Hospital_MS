package hos.demo.dto;

public class DoctorCreationResponse {
    private int doctor_id;
    private String name;
    private String email;
    private String password;

    public DoctorCreationResponse(){}

    public DoctorCreationResponse(int doctor_id, String name, String email, String password){
        this.doctor_id=doctor_id;
        this.name=name;
        this.email=email;
        this.password=password;
    }


    public int getDoctor_id(){
        return doctor_id;
    }

    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public String getPassword(){
        return password;
    }



    public void setDoctor_id(int doctor_id){
        this.doctor_id=doctor_id;
    }


    public void setName(String name){
        this.name=name;
    }

    public void setEmail(String email){
        this.email=email;
    }

    public void setPassword(String password){
        this.password=password;
    }


}
