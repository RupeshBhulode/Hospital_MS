package hos.demo.service;


import hos.demo.dto.AppointmentCountByDay;
import hos.demo.dto.PatientRegisterRequest;
import hos.demo.model.Patient;
import hos.demo.model.User;
import hos.demo.repo.UserRepository;
import hos.demo.repo.PatientRepository;
//import hos.demo.repository.PatientJsonRepository;
//import hos.demo.repository.UserJsonRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PatientRegistrationService {

    private final PatientRepository patientRepo;
    private final UserRepository userRepo;

    public PatientRegistrationService(
            PatientRepository patientRepo,
            UserRepository userRepo) {
        this.patientRepo = patientRepo;
        this.userRepo = userRepo;
    }

    public String registerPatient(PatientRegisterRequest request) {

        // 🔢 Auto-increment patient_id
        List<Patient> patients = patientRepo.findAll();
        int nextPatientId = patients.size() + 1;

        Patient patient = new Patient();
        patient.setPatient_id(nextPatientId);
        patient.setName(request.getName());
        patient.setEmail(request.getEmail());
        patient.setAge(request.getAge());
        patient.setPhone(request.getPhone());
        patient.setGender(request.getGender());
        patient.setBlood_group(request.getBlood_group());
        patient.setAddress(request.getAddress());

        patient.setCreated_at(LocalDateTime.now());
        
         patientRepo.save(patient);

        // 🔢 Auto-increment global user id
        List<User> users = userRepo.findAll();
        int nextUserId = users.size() + 1;

        User user = new User();
        user.setId(nextUserId);
        user.setRole("PATIENT");
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        user.setHead_id(0);
        user.setHospital_id(0);
        user.setDoctor_id(0);
        user.setPatient_id(nextPatientId);

        users.add(user);
        userRepo.saveAll(users);
       
        return "PATIENT";
    }



    public List<Patient> getAllPatients(){
        return patientRepo.findAll();
    }


    public int getCountPatients(){
       return (int)patientRepo.count();

    }

    public List<AppointmentCountByDay> getPatientCountsByWeek() {

    List<Patient> patients = patientRepo.findAll();

    LocalDate today = LocalDate.now();
    LocalDate startDate = today.minusDays(6);

    Map<LocalDate, Integer> map = new HashMap<>();

    for (int i = 0; i < 7; i++) {
        map.put(startDate.plusDays(i), 0);
    }

    for (Patient p : patients) {
        LocalDate date = p.getCreatedAt().toLocalDate();

        if (!date.isBefore(startDate) && !date.isAfter(today)) {
            map.put(date, map.get(date) + 1);
        }
    }

    List<AppointmentCountByDay> result = new ArrayList<>();

    for (int i = 0; i < 7; i++) {
        LocalDate date = startDate.plusDays(i);

        result.add(new AppointmentCountByDay(
                date.getDayOfWeek().toString(),
                date.toString(),
                map.get(date)
        ));
    }

    return result;
}

   

}
