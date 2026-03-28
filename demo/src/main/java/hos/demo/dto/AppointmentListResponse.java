package hos.demo.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentListResponse {

    private int appointment_id;
    private LocalDate date;
    private LocalTime time;
    private String doctor_name;
    private String hospital_name;
    private String patient_name;
    private String status;

   
    public AppointmentListResponse() {}

  
    public AppointmentListResponse(
            int appointment_id,
            LocalDate date,
            LocalTime time,
            String doctor_name,
            String hospital_name,
            String patient_name,
            String status) {

        this.appointment_id = appointment_id;
        this.date = date;
        this.time = time;
        this.doctor_name = doctor_name;
        this.hospital_name = hospital_name;
        this.patient_name = patient_name;
        this.status = status;
    }

    public int getAppointment_id() {
        return appointment_id;
    }

    public void setAppointment_id(int appointment_id) {
        this.appointment_id = appointment_id;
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

    public String getPatient_name() {
        return patient_name;
    }

    public void setPatient_name(String patient_name) {
        this.patient_name = patient_name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
