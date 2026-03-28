package hos.demo.dto;

public class DoctorListByPatient {
    private int doctor_id;
    private String name;
    private String email;

    public DoctorListByPatient(){}

    public DoctorListByPatient(int doctor_id,String name, String email){
        this.doctor_id=doctor_id;
        this.name=name;
        this.email=email;
    } 
   
    public int getDoctor_id(){
        return doctor_id;
    }
     
    public void setDoctor_id(int doctor_id){
        this.doctor_id=doctor_id;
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
}
