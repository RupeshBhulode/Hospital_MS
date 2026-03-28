package hos.demo.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import hos.demo.model.Patient;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PatientJsonRepository {

    private static final String FILE_PATH =
            System.getProperty("user.dir") + "/data/patients.json";

    private List<Patient> patients = new ArrayList<>();
    private final ObjectMapper mapper = new ObjectMapper();

    public PatientJsonRepository() {
        // ✅ Register JavaTimeModule to handle LocalDateTime
        mapper.registerModule(new JavaTimeModule());
    }

    @PostConstruct
    public void loadPatients() {
        try {
            File file = new File(FILE_PATH);
            if (file.exists()) {
                patients = mapper.readValue(
                        file,
                        new TypeReference<List<Patient>>() {}
                );
            } else {
                file.getParentFile().mkdirs();
                mapper.writeValue(file, patients);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Patient> findAll() {
        return patients;
    }

    public void saveAll(List<Patient> patientsToSave) {
        try {
            // ✅ Update the in-memory list FIRST
            this.patients = new ArrayList<>(patientsToSave);
            
            // ✅ Then save to file
            mapper.writerWithDefaultPrettyPrinter()
                  .writeValue(new File(FILE_PATH), this.patients);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Add a save() method for single patient
    public void save(Patient patient) {
        this.patients.add(patient);
        saveAll(this.patients);
    }

    public int count(){
        return patients.size();
    }
}