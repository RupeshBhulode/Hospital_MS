package hos.demo.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import hos.demo.dto.AppointmentCancel;
import hos.demo.dto.AppointmentCreationRequest;
import hos.demo.dto.AppointmentCreationResponse;

import hos.demo.dto.AppointmentListByPatients;
import hos.demo.dto.DoctorListByDoctor;
import hos.demo.dto.New_Hospital_List;


import hos.demo.service.AppointmentService;
import hos.demo.service.HospitalService;
import hos.demo.service.HeadDoctorService;

@RestController
@RequestMapping("/patient")
public class PatientController {
    private final HospitalService hs;
    private final HeadDoctorService hds;
    private final AppointmentService as;


    public PatientController(HospitalService hs, HeadDoctorService hds, AppointmentService as ){
        this.hs=hs;
        this.hds=hds;
        this.as=as;
    }



    @GetMapping("/hospitals")
    public List<New_Hospital_List> getHospitals(){
        return hs.getAllHospitals();
    }


    
    @GetMapping("/doctors/{hospitalId}")
   public List<DoctorListByDoctor> getDoctorsByHospital(@PathVariable int hospitalId) {
       return hds.getDoctorsByHospitalByPatient(hospitalId);
   }


    @PostMapping("/appointments")
    public AppointmentCreationResponse createAppointment(Authentication a, @RequestBody AppointmentCreationRequest appointment){
        int patientId=(int) a.getCredentials();
        return as.createAppointment(patientId,appointment);
    }



    @PutMapping("/appointments/{appointmentId}/cancel")
    public AppointmentCancel cancelAppointment( Authentication a, @PathVariable int appointmentId){
       int patientId=(int) a.getCredentials();
        return as.cancelAppointmentByPatient(patientId, appointmentId);
    }



    @GetMapping("/appointments")
public List<AppointmentListByPatients> getMyAppointments(Authentication a) {
    int patientId=(int) a.getCredentials();
    return as.getAppointmentsByPatient(patientId);
}



}
