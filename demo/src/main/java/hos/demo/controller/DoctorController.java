package hos.demo.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import hos.demo.dto.AppointmentByDoctor;
import hos.demo.dto.DoctorListByDoctor;
import hos.demo.dto.DoctorResponse;
import hos.demo.service.AppointmentService;
import hos.demo.service.HeadDoctorService;


@RestController
@RequestMapping("/doctor")
public class DoctorController {

   
    private final HeadDoctorService headDoctorService;
    private final AppointmentService appointmentService;

    public DoctorController(HeadDoctorService headDoctorService , AppointmentService appointmentService){
        this.headDoctorService = headDoctorService;
        this.appointmentService=appointmentService;
    }



    @GetMapping("/hospital")
    public List<DoctorResponse> getDoctorsByHospital(Authentication a){
        int doctorId=(int) a.getCredentials();

        return headDoctorService.getDoctorsByHospital(doctorId);
    }


    @GetMapping("/appointments")
    public List<AppointmentByDoctor> getDoctorAppointments(Authentication a) {
        int doctorId= (int) a.getCredentials();
        return appointmentService.getAppointmentsByDoctor(doctorId);
    }
    
    @PutMapping("/appointments/{appointmentId}")
    public AppointmentByDoctor updateAppointmentStatus(Authentication a, @PathVariable int appointmentId , @RequestParam String status){
        int doctorId=(int) a.getCredentials();
        return appointmentService.updateStatusByDoctor( doctorId, appointmentId , status);
    }



}
