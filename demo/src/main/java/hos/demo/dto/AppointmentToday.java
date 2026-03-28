package hos.demo.dto;

import java.time.LocalTime;

public class AppointmentToday {
    private String doctor_name;
    private String patient_name;
    private String hospital_name;
    private LocalTime time;
    private String status;

    public AppointmentToday(String doctor_name, String patient_name, String hospital_name, LocalTime time,
            String status) {
        this.doctor_name = doctor_name;
        this.patient_name = patient_name;
        this.hospital_name = hospital_name;
        this.time = time;
        this.status = status;
    }

    // Doctor Name
    public String getDoctor_name() {
        return doctor_name;
    }

    public void setDoctor_name(String doctor_name) {
        this.doctor_name = doctor_name;
    }

    // Patient Name
    public String getPatient_name() {
        return patient_name;
    }

    public void setPatient_name(String patient_name) {
        this.patient_name = patient_name;
    }

    // Hospital Name
    public String getHospital_name() {
        return hospital_name;
    }

    public void setHospital_name(String hospital_name) {
        this.hospital_name = hospital_name;
    }

    // Time
    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    // Status
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}