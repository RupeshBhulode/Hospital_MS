package hos.demo.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentByDoctor {

    private int appointmentId;
    private String patientName;
    private LocalDate date;
    private LocalTime time;
    private String status;

   
    public AppointmentByDoctor() {
    }

   
    public AppointmentByDoctor(int appointmentId, String patientName, LocalDate date, LocalTime time, String status) {
        this.appointmentId = appointmentId;
        this.patientName = patientName;
        this.date = date;
        this.time = time;
        this.status = status;
    }

  
    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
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
