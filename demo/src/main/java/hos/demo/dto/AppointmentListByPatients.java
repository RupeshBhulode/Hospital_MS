package hos.demo.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentListByPatients {
    private int appointmentId;
    private String doctor_name;
    private String hospital_name;
    private LocalDate date;
    private LocalTime time;
    private String status;

   
    public AppointmentListByPatients() {
    }

   
    public AppointmentListByPatients(int appointmentId,String doctor_name, String hospital_name, LocalDate date, LocalTime time, String status) {
        this.appointmentId=appointmentId;
        this.doctor_name = doctor_name;
        this.hospital_name = hospital_name;
        this.date = date;
        this.time = time;
        this.status = status;
    }
   
    public int getAppointmentId(){
        return appointmentId;
    }


    public void setAppointmentId(int appointmentId){
        this.appointmentId=appointmentId;
    }
   
    public String getDoctor_name() {
        return doctor_name;
    }

    public void setDoctor_name(String doctor_name) {
        this.doctor_name = doctor_name;
    }

    public String getHospital_name() {
        return hospital_name;
    }

    public void setHospital_name(String hospital_name) {
        this.hospital_name = hospital_name;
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
