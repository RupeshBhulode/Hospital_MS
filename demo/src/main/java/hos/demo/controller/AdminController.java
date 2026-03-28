package hos.demo.controller;

import hos.demo.dto.AppointmentCountByDay;
import hos.demo.dto.AppointmentListResponse;
import hos.demo.dto.Counts;
import hos.demo.dto.DoctorListResponse;
import hos.demo.dto.HeadDoctorCreationResponse;
import hos.demo.dto.HeadDoctorListResponse;
import hos.demo.dto.HeadDoctorResponse;
import hos.demo.dto.HeadRequest;
import hos.demo.dto.HospitalIdNameDTO;
import hos.demo.dto.HospitalRequest;
import hos.demo.dto.HospitalResponse;
import hos.demo.dto.New_Hospital_List;
import hos.demo.dto.AppointmentToday;

import hos.demo.model.Patient;

import hos.demo.service.HospitalService;
import hos.demo.service.PatientRegistrationService;
import hos.demo.service.AppointmentService;
import hos.demo.service.HeadDoctorService;
import hos.demo.service.HeadService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final HospitalService hospitalService;
    private final HeadService headService;
    private final HeadDoctorService headDoctorService;
    private final PatientRegistrationService patientRegistrationService;
    private final AppointmentService appointmentService;

    public AdminController(HospitalService hospitalService,
            HeadService headService, HeadDoctorService headDoctorService,
            PatientRegistrationService patientRegistrationService, AppointmentService appointmentService) {
        this.hospitalService = hospitalService;
        this.headService = headService;
        this.headDoctorService = headDoctorService;
        this.patientRegistrationService = patientRegistrationService;
        this.appointmentService = appointmentService;

    }

    /* ==================== Hospital ================== */
    @PostMapping("/hospital")
    public HospitalResponse createHospital(@RequestBody HospitalRequest hospital) {
        return hospitalService.createHospital(hospital);
    }

    @GetMapping("/hospital")
    public List<New_Hospital_List> getHospitals() {
        return hospitalService.getAllHospitals();
    }

    @GetMapping("/hospital/{id}")
    public HospitalResponse getHospital(@PathVariable int id) {
        return hospitalService.getHospital(id);
    }

    @PutMapping("/hospital/{id}")
    public HospitalResponse updateHospital(@PathVariable int id, @RequestBody HospitalRequest hospital) {
        return hospitalService.updateHospital(id, hospital);
    }

    /* ================== Head Doctor ======================== */

    @PostMapping("/head_doctor")
    public HeadDoctorCreationResponse createHeadDoctor(@RequestBody HeadRequest request) {

        return headService.createHeadDoctor(request);

    }

    @GetMapping("/head_doctor")
    public List<HeadDoctorListResponse> getHeadDoctors() {
        return headService.getHeadDoctors();

    }

    @GetMapping("/head_doctor/{id}")
    public HeadDoctorResponse getHeadDoctor(@PathVariable int id) {
        return headService.getHeadDoctor(id);
    }

    @PutMapping("/head_doctor/{id}")
    public HeadDoctorResponse updateHeadDoctor(@PathVariable int id, @RequestBody HeadRequest h) {
        return headService.updateHeadDoctor(id, h);
    }

    /* ===================Doctors============================= */

    @GetMapping("/doctors")
    public List<DoctorListResponse> getAllDoctors() {
        return headDoctorService.getAllDoctors();
    }

    /* ================== Patients ======================= */

    @GetMapping("/patients")
    public List<Patient> getAllPatients() {
        return patientRegistrationService.getAllPatients();
    }

    /* ======================= Appointments ============= */

    @GetMapping("/appointments")
    public List<AppointmentListResponse> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    /* Get Those Hospitals whose head id =0 */

    @GetMapping("/hospital_required")
    public List<HospitalIdNameDTO> getRequiredHospital() {

        return hospitalService.getRequiredHospital();
    }

    @GetMapping("/counts")
    public Counts getCounts() {
        int p = patientRegistrationService.getCountPatients();
        int h = hospitalService.getCountHospitals();
        int a = appointmentService.getCountAppointments();
        int d = headDoctorService.getCountDoctors();
        return new Counts(p, h, d, a);
    }


    // Add this to your AdminController (or wherever you have admin endpoints)

@GetMapping("/appointments/weekly-stats")
public ResponseEntity<List<AppointmentCountByDay>> getWeeklyAppointmentStats() {
    List<AppointmentCountByDay> stats = appointmentService.getAppointmentCountsByWeek();
    return ResponseEntity.ok(stats);
}


@GetMapping("/patients/weekly-stats")
public List<AppointmentCountByDay> weeklyPatients(){
    return patientRegistrationService.getPatientCountsByWeek();
}

@GetMapping("/appointment/today")
public List<AppointmentToday> appointmentToday(){
    return appointmentService.appointmentToday();
}


}
