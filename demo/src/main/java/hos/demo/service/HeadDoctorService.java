package hos.demo.service;

import hos.demo.dto.DoctorCreationResponse;
import hos.demo.dto.DoctorListByDoctor;
import hos.demo.dto.DoctorListByHeadResponse;
import hos.demo.dto.DoctorListResponse;
import hos.demo.dto.DoctorRequest;
import hos.demo.dto.DoctorResponse;
import hos.demo.model.Doctor;
import hos.demo.model.Hospital;
import hos.demo.model.User;
import hos.demo.repo.HospitalRepository;
import hos.demo.repo.UserRepository;

//import hos.demo.repository.DoctorJsonRepository;
import hos.demo.repo.DoctorRepository;

//import hos.demo.repository.HospitalJsonRepository;
//import hos.demo.repository.UserJsonRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class HeadDoctorService {

    private final UserRepository userRepo;
    private final HospitalRepository hospitalRepo;
    private final DoctorRepository doctorRepo;

    public HeadDoctorService(UserRepository userRepo, HospitalRepository hospitalRepo,
            DoctorRepository doctorRepo) {
        this.userRepo = userRepo;
        this.hospitalRepo = hospitalRepo;
        this.doctorRepo = doctorRepo;
    }

    public DoctorCreationResponse createDoctor(int headId, DoctorRequest request) {

        List<User> users = userRepo.findAll();
        List<Doctor> doctors = doctorRepo.findAll();

        User headDoctor = null;
        for (User user : users) {
            if ("HEAD_DOCTOR".equals(user.getRole())
                    && user.getHead_id() == headId) {
                headDoctor = user;
                break;
            }
        }

        if (headDoctor == null) {
            throw new RuntimeException("Head Doctor not found");
        }

        int newId = users.size() + 1;
        int nextDoctorId = 1;
        for (User user : users) {
            if ("DOCTOR".equals(user.getRole())) {
                nextDoctorId = Math.max(nextDoctorId, user.getDoctor_id() + 1);
            }
        }
        User doctor = new User();
        doctor.setId(newId);
        doctor.setName(request.getName());
        doctor.setEmail(request.getEmail());

        // ✅ YOUR RULES
        doctor.setRole("DOCTOR");
        doctor.setPassword("1234");
        doctor.setHead_id(headDoctor.getHead_id());
        doctor.setHospital_id(headDoctor.getHead_id());
        doctor.setDoctor_id(nextDoctorId);

        users.add(doctor);
        userRepo.saveAll(users);

        Doctor d = new Doctor();

        d.setDoctor_id(nextDoctorId);
        d.setHospital_id(headId);
        d.setName(request.getName());
        d.setEmail(request.getEmail());
        d.setPhone(request.getPhone());
        d.setSpecilization(request.getSpecilization());
        d.setYear_experience(request.getYear_experience());
        d.setEducation(request.getEducation());
        d.setFees(request.getFees());

        doctors.add(d);
        doctorRepo.save(d);

        return new DoctorCreationResponse(doctor.getDoctor_id(), doctor.getName(), doctor.getEmail(),
                doctor.getPassword());
    }

    public List<DoctorListResponse> getAllDoctors() {
        List<User> users = userRepo.findAll();
        List<Hospital> hospitals = hospitalRepo.findAll();
        List<Doctor> doctors = doctorRepo.findAll();
        List<DoctorListResponse> doctors_r = new ArrayList<>();

        HashMap<Integer, String> hmap = new HashMap<>();
        for (User u : users) {
            if ("DOCTOR".equals(u.getRole())) {
                hmap.put(u.getHospital_id(), u.getPassword());
            }
        }

        for (Doctor d : doctors) {

            for (Hospital h : hospitals) {

                if (d.getHospital_id() == h.getId()) {

                    DoctorListResponse dto = new DoctorListResponse(
                            d.getDoctor_id(),
                            d.getName(),
                            d.getEmail(),
                            hmap.get(h.getId()),
                            h.getId(),
                            h.getName(),
                            d.getPhone(),
                            d.getSpecilization(),
                            d.getYear_experience(),
                            d.getEducation(),
                            d.getFees()

                    );

                    doctors_r.add(dto);
                    break; // hospital found, stop inner loop
                }
            }
        }

        return doctors_r;

    }

    public List<DoctorListByHeadResponse> getDoctorsByHead(int headId) {
        List<Integer> dr = new ArrayList<>();

        List<Hospital> hospitals = hospitalRepo.findAll();
        List<User> users = userRepo.findAll();
        List<Doctor> doctors = doctorRepo.findAll();
        List<DoctorListByHeadResponse> result = new ArrayList<>();
        for (User u : users) {
            if ("DOCTOR".equals(u.getRole()) && (u.getHead_id() == headId)) {
                dr.add(u.getDoctor_id());
            }
        }

        HashMap<Integer, String> hmap = new HashMap<>();
        for (Hospital h : hospitals) {
            hmap.put(h.getId(), h.getName());
        }

        for (Integer id : dr) {
            for (Doctor d : doctors) {

                if (id == d.getDoctor_id()) {
                    DoctorListByHeadResponse dto = new DoctorListByHeadResponse(
                            id,
                            d.getName(),
                            d.getEmail(),
                            hmap.get(d.getHospital_id()),
                            d.getSpecilization());

                    result.add(dto);

                }

            }
        }

        return result;

    }


    
    public DoctorResponse getDoctorByHead(int headId, int doctorId) {

        List<User> users = userRepo.findAll();
        boolean present = false;
        for (User u : users) {
            if ((u.getHead_id() == headId) && (u.getDoctor_id() == doctorId)) {
                present = true;
                break;
            }
        }

        if (!present) {
            return null;
        }

        List<Doctor> doctors = doctorRepo.findAll();
        DoctorResponse dto = null;
        for (Doctor d : doctors) {
            if (d.getDoctor_id() == doctorId) {
                dto = new DoctorResponse(
                        d.getName(),
                        d.getEmail(),
                        d.getPhone(),
                        d.getSpecilization(),
                        d.getYear_experience(),
                        d.getEducation(),
                        d.getFees());
            }
        }

        return dto;

    }

    public DoctorResponse updateDoctorByHead(
            int headId, int doctorId, DoctorRequest request) {
        List<User> users = userRepo.findAll();
        boolean present = false;
        for (User u : users) {
            if ((u.getHead_id() == headId) && (u.getDoctor_id() == doctorId)) {
                present = true;
                break;
            }
        }

        if (!present) {
            return null;
        }
        List<Doctor> doctors = doctorRepo.findAll();

        for (Doctor d : doctors) {
            if (d.getDoctor_id() == doctorId) {
                d.setName(request.getName());
                d.setEmail(request.getEmail());
                d.setPhone(request.getPhone());
                d.setSpecilization(request.getSpecilization());
                d.setYear_experience(request.getYear_experience());
                d.setEducation(request.getEducation());
                d.setFees(request.getFees());
            }
        }

        throw new RuntimeException("Doctor not found under this head doctor");
    }

    public void deleteDoctorByHead(int headId, int doctorId) {

        List<User> users = userRepo.findAll();

        boolean removed = users.removeIf(u -> "DOCTOR".equals(u.getRole())
                && u.getHead_id() == headId
                && u.getDoctor_id() == doctorId);

        if (!removed) {
            throw new RuntimeException("Doctor not found under this head doctor");
        }

        userRepo.saveAll(users);
    }

    public List<DoctorResponse> getDoctorsByHospital(int doctorId) {
        List<User> users = userRepo.findAll();
        List<Doctor> doctors = doctorRepo.findAll();
        List<DoctorResponse> r_doctor = new ArrayList<>();
        int hospital_id = 0;

        for (User u : users) {
            if ("DOCTOR".equals(u.getRole()) && (u.getDoctor_id() == doctorId)) {
                hospital_id = u.getHospital_id();
                break;
            }
        }

        for (Doctor d : doctors) {
            if (d.getHospital_id() == hospital_id) {
                DoctorResponse dto = new DoctorResponse(
                        d.getName(),
                        d.getEmail(),
                        d.getPhone(),
                        d.getSpecilization(),
                        d.getYear_experience(),
                        d.getEducation(),
                        d.getFees());

                r_doctor.add(dto);
            }

        }

        return r_doctor;

    }

    public List<DoctorListByDoctor> getDoctorsByHospitalByPatient(int hospital_id) {
        List<User> users = userRepo.findAll();
        List<DoctorListByDoctor> result = new ArrayList<>();

        for (User u : users) {
            if ("DOCTOR".equals(u.getRole()) && (u.getHospital_id() == hospital_id)) {
                DoctorListByDoctor dto = new DoctorListByDoctor(u.getDoctor_id(), u.getName(), u.getEmail());
                result.add(dto);
            }
        }

        return result;
    }

    public int getCountDoctors() {
        List<User> users = userRepo.findAll();
        int count = 0;
        for (User u : users) {
            if ("DOCTOR".equals(u.getRole())) {
                count += 1;
            }
        }

        return count;
    }

}
