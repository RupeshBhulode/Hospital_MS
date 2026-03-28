package hos.demo.service;

import hos.demo.dto.HeadDoctorCreationResponse;
import hos.demo.dto.HeadDoctorListResponse;
import hos.demo.dto.HeadDoctorResponse;
import hos.demo.dto.HeadRequest;
import hos.demo.model.Hospital;
import hos.demo.model.User;
import hos.demo.repo.UserRepository;
import hos.demo.repo.HospitalRepository;
//import hos.demo.repository.HospitalJsonRepository;
//import hos.demo.repository.UserJsonRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class HeadService {

    private final UserRepository userRepo;
    private final HospitalRepository hospitalRepo;

    public HeadService(UserRepository userRepo, HospitalRepository hospitalRepo) {
        this.userRepo = userRepo;
        this.hospitalRepo = hospitalRepo;
    }

    public HeadDoctorCreationResponse createHeadDoctor(HeadRequest request) {

        List<User> users = userRepo.findAll();
        List<Hospital> hospitals= hospitalRepo.findAll();

        for (User user : users) {
            if ("HEAD_DOCTOR".equals(user.getRole())
                    && user.getHospital_id() == request.getHospital_id()) {

                throw new RuntimeException(
                        "Head Doctor already exists for this hospital");
            }
        }


        String hospitalName="Unknown";

        for(Hospital h:hospitals){
            if(h.getId()==request.getHospital_id()){
                hospitalName=h.getName();
            }
        }

        int newId = users.size() + 1;

        User headDoctor = new User();
        headDoctor.setId(newId);
        headDoctor.setName(request.getName());
        headDoctor.setEmail(request.getEmail());
        headDoctor.setPassword("1234"); 
        headDoctor.setRole("HEAD_DOCTOR"); 
        headDoctor.setHospital_id(request.getHospital_id());
        headDoctor.setHead_id(request.getHospital_id()); 

        users.add(headDoctor);
        userRepo.saveAll(users);

        return new HeadDoctorCreationResponse(headDoctor.getName(), headDoctor.getEmail(),headDoctor.getHospital_id(),hospitalName,headDoctor.getPassword());
    }

    public List<HeadDoctorListResponse> getHeadDoctors() {

        List<User> users = userRepo.findAll();
        List<Hospital> hospitals = hospitalRepo.findAll();

        List<HeadDoctorListResponse> result = new ArrayList<>();

        for (User u : users) {

            if (!"HEAD_DOCTOR".equals(u.getRole())) {
                continue; // skip non head-doctors
            }

            for (Hospital h : hospitals) {

                if (u.getHospital_id() == h.getId()) {

                    HeadDoctorListResponse dto = new HeadDoctorListResponse(
                            u.getHead_id(),
                            u.getEmail(),
                            u.getName(),
                            h.getName(),
                            u.getHospital_id());

                    result.add(dto);
                    break; // hospital found, stop inner loop
                }
            }
        }

        return result;
    }

    // READ ONE HEAD DOCTOR
    public HeadDoctorResponse getHeadDoctor(int id) {
        User user = userRepo.findAll()
                .stream()
                .filter(u -> u.getHead_id() == id && "HEAD_DOCTOR".equals(u.getRole()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Head Doctor not found"));

        return new HeadDoctorResponse(user.getName(), user.getEmail());
    }

    // UPDATE HEAD DOCTOR
    public HeadDoctorResponse updateHeadDoctor(int id, HeadRequest request) {
        List<User> users = userRepo.findAll();

        for (User u : users) {
            if (u.getHead_id() == id && "HEAD_DOCTOR".equals(u.getRole())) {
                u.setName(request.getName());
                u.setEmail(request.getEmail());
                userRepo.saveAll(users);

                return new HeadDoctorResponse(u.getName(), u.getEmail());
            }
        }
        throw new RuntimeException("Head Doctor not found");
    }

}
