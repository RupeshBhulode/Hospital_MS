package hos.demo.dto;

public class HeadDoctorListResponse {
    private int head_id;
    private String email;
    private String name;
    private String hospital_name;
    private int hospital_id;

    public HeadDoctorListResponse(){}

    public HeadDoctorListResponse(int head_id, String email, String name, String hospital_name, int hospital_id){
        this.head_id=head_id;
        this.email=email;
        this.name=name;
        this.hospital_name=hospital_name;
        this.hospital_id=hospital_id;

    }


    public int getHead_id(){
        return head_id;
    }
    public String getEmail(){
        return email;
    }

    public String getName(){
        return name;
    }

    public String getHospital_name(){
        return hospital_name;
    }

    public int getHospital_id(){
        return hospital_id;
    }

    public void setHead_id(int head_id){
        this.head_id=head_id;
    }

    public void setEmail(String email){
        this.email=email;
    }

    public void setName(String name){
        this.name=name;
    }
    
    public void setHospital_name(String hospital_name){
        this.hospital_name=hospital_name;
    }


    public void setHospital_id(int hospital_id){
        this.hospital_id=hospital_id;
    }





}
