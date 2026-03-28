package hos.demo.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentCreationResponse {

    private String hospital_name;
    private String doctor_name;
    private LocalDate date;
    private LocalTime time;
    private String status;

   
    public AppointmentCreationResponse() {
    }

    
    public AppointmentCreationResponse(String hospital_name, String doctor_name, LocalDate date, LocalTime time, String status) {
        this.hospital_name = hospital_name;
        this.doctor_name = doctor_name;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    
    public String getHospital_name() {
        return hospital_name;
    }

    public void setHospital_name(String hospital_name) {
        this.hospital_name = hospital_name;
    }

    public String getDoctor_name() {
        return doctor_name;
    }

    public void setDoctor_name(String doctor_name) {
        this.doctor_name = doctor_name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
