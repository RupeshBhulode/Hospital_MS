package hos.demo.repository;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;


import hos.demo.model.Doctor;
import jakarta.annotation.PostConstruct;

@Repository
public class DoctorJsonRepository {
   private static final String FILE_PATH= System.getProperty("user.dir") + "/data/doctors.json";
   private List<Doctor> doctors = new ArrayList<>();
    private final ObjectMapper mapper = new ObjectMapper();



    @PostConstruct
    public void loadDoctors() {
         try {
            mapper.registerModule(new JavaTimeModule());

            File file = new File(FILE_PATH);
            if (file.exists()) {
                doctors = mapper.readValue(
                        file,
                        new TypeReference<List<Doctor>>() {}
                );
            } else {
                file.getParentFile().mkdirs();
                mapper.writeValue(file, doctors);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    public List<Doctor> findAll() {
        return new ArrayList<>(doctors);
    }
    

    public void save(Doctor doctor) {
        doctors.add(doctor);
        saveAll(doctors);
    }


public void saveAll(List<Doctor> doctors) {
        try {
            mapper.writerWithDefaultPrettyPrinter()
                  .writeValue(new File(FILE_PATH), doctors);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


public int count(){
    return doctors.size();
}

}
