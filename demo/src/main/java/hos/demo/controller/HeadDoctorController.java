package hos.demo.controller;

import hos.demo.dto.AppointmentListByHeadResponse;
import hos.demo.dto.DoctorCreationResponse;
import hos.demo.dto.DoctorListByHeadResponse;
import hos.demo.dto.DoctorRequest;
import hos.demo.dto.DoctorResponse;

import hos.demo.service.AppointmentService;
import hos.demo.service.HeadDoctorService;


import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@RestController
@RequestMapping("/head-doctor")
public class HeadDoctorController {

    private final AppointmentService appointmentService;

    private final HeadDoctorService headDoctorService;
   

    public HeadDoctorController(HeadDoctorService headDoctorService, 
            AppointmentService appointmentService) {
        this.headDoctorService = headDoctorService;
        
        this.appointmentService = appointmentService;
    }

    @PostMapping("/doctor")
    public DoctorCreationResponse createDoctor(
          
            @RequestBody DoctorRequest request , Authentication authentication) {
            int headDoctorId=(int) authentication.getCredentials();
        return headDoctorService.createDoctor(headDoctorId, request);
    }

    @GetMapping("/doctors")
    public List<DoctorListByHeadResponse> getDoctors() {
        Authentication auth=SecurityContextHolder.getContext().getAuthentication();
        int headId= (int) auth.getCredentials();
        return headDoctorService.getDoctorsByHead(headId);
    }

    // READ ONE
    @GetMapping("/doctor/{doctorId}")
    public DoctorResponse getDoctor(

            @PathVariable int doctorId, Authentication authentication) {

        int headId = (int) authentication.getCredentials();
        return headDoctorService.getDoctorByHead(headId, doctorId);
    }

    // UPDATE
    @PutMapping("/doctor/{doctorId}")
    public DoctorResponse updateDoctor(
            
            @PathVariable int doctorId,
            @RequestBody DoctorRequest request, Authentication authentication) {

     int headId= (int) authentication.getCredentials();           
        return headDoctorService.updateDoctorByHead(headId, doctorId, request);
    }

    // DELETE
    @DeleteMapping("/doctor/{doctorId}")
    public String deleteDoctor(
           Authentication authentication,
            @PathVariable int doctorId) {

           int headId= (int) authentication.getCredentials();       
        headDoctorService.deleteDoctorByHead(headId, doctorId);
        return "Doctor deleted successfully";
    }

    /* ============ Appointments ================ */

    @GetMapping("appointments")
    public List<AppointmentListByHeadResponse> getAppointmentsByHospital(Authentication authentication) {
         int headId= (int) authentication.getCredentials();
        return appointmentService.getAppointmentsByHospital(headId);
    }

}
