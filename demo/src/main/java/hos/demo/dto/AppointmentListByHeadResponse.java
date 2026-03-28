package hos.demo.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentListByHeadResponse {

    private int appointment_id;
    private LocalDate appointment_date;
    private LocalTime appointment_time;
    private String doctor_name;
    private String patient_name;
    private String status;

    
    public AppointmentListByHeadResponse() {
    }

   
    public AppointmentListByHeadResponse(int appointment_id,
                                         LocalDate appointment_date,
                                         LocalTime appointment_time,
                                         String doctor_name,
                                         String patient_name,
                                         String status) {
        this.appointment_id = appointment_id;
        this.appointment_date = appointment_date;
        this.appointment_time = appointment_time;
        this.doctor_name = doctor_name;
        this.patient_name = patient_name;
        this.status = status;
    }

  
    public int getAppointment_id() {
        return appointment_id;
    }

    public void setAppointment_id(int appointment_id) {
        this.appointment_id = appointment_id;
    }

    public LocalDate getAppointment_date() {
        return appointment_date;
    }

    public void setAppointment_date(LocalDate appointment_date) {
        this.appointment_date = appointment_date;
    }

    public LocalTime getAppointment_time() {
        return appointment_time;
    }

    public void setAppointment_time(LocalTime appointment_time) {
        this.appointment_time = appointment_time;
    }

    public String getDoctor_name() {
        return doctor_name;
    }

    public void setDoctor_name(String doctor_name) {
        this.doctor_name = doctor_name;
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

