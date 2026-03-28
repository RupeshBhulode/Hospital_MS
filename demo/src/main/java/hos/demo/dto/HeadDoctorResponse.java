package hos.demo.dto;

public class HeadDoctorResponse {
    private String email;
    private String name;
    
    public HeadDoctorResponse(){}

    public HeadDoctorResponse(String name, String email){
        this.name=name;
        this.email=email;
    }


    public String getEmail(){
        return email;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name=name;
    }


    public void setEmail(String email){
        this.email=email;
    }
}
