package hos.demo.dto;

public class Counts {

    private int patientCount;
    private int hospitalCount;
    private int doctorCount;
    private int appointmentCount;

    // Constructor
    public Counts(int patientCount, int hospitalCount, int doctorCount, int appointmentCount) {
        this.patientCount = patientCount;
        this.hospitalCount = hospitalCount;
        this.doctorCount = doctorCount;
        this.appointmentCount = appointmentCount;
    }

    // Default constructor (IMPORTANT for JSON)
    public Counts() {}

    // Getters & Setters
    public int getPatientCount() {
        return patientCount;
    }

    public void setPatientCount(int patientCount) {
        this.patientCount = patientCount;
    }

    public int getHospitalCount() {
        return hospitalCount;
    }

    public void setHospitalCount(int hospitalCount) {
        this.hospitalCount = hospitalCount;
    }

    public int getDoctorCount() {
        return doctorCount;
    }

    public void setDoctorCount(int doctorCount) {
        this.doctorCount = doctorCount;
    }

    public int getAppointmentCount() {
        return appointmentCount;
    }

    public void setAppointmentCount(int appointmentCount) {
        this.appointmentCount = appointmentCount;
    }
}
