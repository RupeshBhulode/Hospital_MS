package hos.demo.service;

import hos.demo.dto.HospitalIdNameDTO;
import hos.demo.dto.HospitalRequest;
import hos.demo.dto.HospitalResponse;
import hos.demo.dto.New_Hospital_List;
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
public class HospitalService {

    private final HospitalRepository hospitalRepo;
    private final UserRepository userRepo;
    public HospitalService(HospitalRepository hospitalRepo , UserRepository userRepo) {
        this.hospitalRepo = hospitalRepo;
        this.userRepo= userRepo;
    }

    public HospitalResponse createHospital(HospitalRequest r) {
       

        List<Hospital> hospitals = hospitalRepo.findAll();
         Hospital h=new Hospital();
        h.setName(r.getName());
        h.setAddress(r.getAddress());
        h.setId(hospitals.size() + 1);
        h.setCity(r.getCity());
        h.setState(r.getState());
        h.setLandline_no(r.getLandline_no());

        hospitals.add(h);

        hospitalRepo.saveAll(hospitals);
        return new HospitalResponse(h.getId() ,h.getName(), h.getAddress() , h.getCity(), h.getState(), h.getLandline_no());
    }

    public List<New_Hospital_List> getAllHospitals() {
        List<Hospital> hospitals= hospitalRepo.findAll();
        List<New_Hospital_List> result=new ArrayList<>();

        for(Hospital h:hospitals){
            result.add(new New_Hospital_List(
                h.getId(),
                h.getName(),
                h.getState()
            ));
        }

        return result;
    }

    public HospitalResponse getHospital(int id) {
        Hospital h= hospitalRepo.findAll()
                .stream()
                .filter(hh -> hh.getId() == id)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Hospital not found"));


                return new HospitalResponse(h.getId() ,h.getName(), h.getAddress() , h.getCity(), h.getState(), h.getLandline_no());
    }

    public HospitalResponse updateHospital(int id, HospitalRequest updated) {
        List<Hospital> hospitals = hospitalRepo.findAll();
        for (Hospital h : hospitals) {
            if (h.getId() == id) {
                h.setName(updated.getName());
                h.setAddress(updated.getAddress());
                 h.setCity(updated.getCity());
        h.setState(updated.getState());
        h.setLandline_no(updated.getLandline_no());
                hospitalRepo.saveAll(hospitals);
                


                return new HospitalResponse(h.getId() ,h.getName(), h.getAddress() , h.getCity(), h.getState(), h.getLandline_no());
            }
        }

        throw new RuntimeException("Hospital not found");
    }


     public List<HospitalIdNameDTO> getRequiredHospital(){
        List<User> users= userRepo.findAll();
        List<Hospital> hospitals= hospitalRepo.findAll();

        List<Integer> hospitalIdsWithHeadDoctor = new ArrayList<>();

        for( User user:users){
            if("HEAD_DOCTOR".equals(user.getRole())){
                hospitalIdsWithHeadDoctor.add(user.getHospital_id());
            }
        }

        List<HospitalIdNameDTO> result=new ArrayList<>();

        for(Hospital hospital: hospitals){
            boolean hasHeadDoctor = false;

            for(Integer hid: hospitalIdsWithHeadDoctor){
                if(hid== hospital.getId()){
                    hasHeadDoctor=true;
                    break;
                }
            }


            if(!hasHeadDoctor){
                result.add(
                    new HospitalIdNameDTO(hospital.getId(), hospital.getName())
                );
            }
        }
        return result;

     }


    public int getCountHospitals(){
        return (int)hospitalRepo.count();
    }


}
