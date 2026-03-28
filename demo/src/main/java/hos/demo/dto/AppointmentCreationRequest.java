package hos.demo.dto;

public class AppointmentCreationRequest {

    private int hospital_id;
    private int doctor_id;
    private String date;
    private String time;

   
    public AppointmentCreationRequest() {
    }

   
    public AppointmentCreationRequest(int hospital_id, int doctor_id, String date, String time) {
        this.hospital_id = hospital_id;
        this.doctor_id = doctor_id;
        this.date = date;
        this.time = time;
    }

    
    public int getHospital_id() {
        return hospital_id;
    }

    public void setHospital_id(int hospital_id) {
        this.hospital_id = hospital_id;
    }

    public int getDoctor_id() {
        return doctor_id;
    }

    public void setDoctor_id(int doctor_id) {
        this.doctor_id = doctor_id;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
