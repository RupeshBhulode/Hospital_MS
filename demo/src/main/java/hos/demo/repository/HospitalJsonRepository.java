package hos.demo.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import hos.demo.model.Hospital;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Repository
public class HospitalJsonRepository {

    private static final String FILE_PATH = System.getProperty("user.dir") + "/data/hospitals.json";

    private List<Hospital> hospitals = new ArrayList<>();
    private final ObjectMapper mapper = new ObjectMapper();

    @PostConstruct
    public void loadHospitals() {
        try {
            File file = new File(FILE_PATH);

            if (file.exists()) {
                hospitals = mapper.readValue(
                        file,
                        new TypeReference<List<Hospital>>() {
                        });
            } else {
                file.getParentFile().mkdirs();
                mapper.writeValue(file, hospitals);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Hospital> findAll() {
        return hospitals;
    }

    public void saveAll(List<Hospital> hospitals) {
        try {
            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File(FILE_PATH), hospitals);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int count(){
        return hospitals.size();
    }
}
