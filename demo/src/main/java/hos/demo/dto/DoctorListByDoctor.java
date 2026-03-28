package hos.demo.dto;

public class DoctorListByDoctor {
    private int doctorId;
    private String name;
    private String email;

    public DoctorListByDoctor(){}

    public DoctorListByDoctor(int doctorId,String name, String email)
    {   this.doctorId=doctorId;
        this.name=name;
        this.email=email;
    }

    public int getDoctorId(){
        return doctorId;
    }

    public void setDoctorId(int doctorId){
        this.doctorId=doctorId;
    }
     
    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email=email;
    }

    public void setName(String name){
        this.name=name;
    }
}
