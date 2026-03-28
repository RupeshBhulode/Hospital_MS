package hos.demo.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import hos.demo.model.Appointment;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Repository
public class AppointmentJsonRepository {

    private static final String FILE_PATH =
            System.getProperty("user.dir") + "/data/appointments.json";

    private List<Appointment> appointments = new ArrayList<>();
    private final ObjectMapper mapper = new ObjectMapper();

    @PostConstruct
    public void loadAppointments() {
        try {
            mapper.registerModule(new JavaTimeModule());

            File file = new File(FILE_PATH);
            if (file.exists()) {
                appointments = mapper.readValue(
                        file,
                        new TypeReference<List<Appointment>>() {}
                );
            } else {
                file.getParentFile().mkdirs();
                mapper.writeValue(file, appointments);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Appointment> findAll() {
        return new ArrayList<>(appointments);
    }

    public void save(Appointment appointment) {
        appointments.add(appointment);
        saveAll(appointments);
    }

    public void saveAll(List<Appointment> appointments) {
        try {
            mapper.writerWithDefaultPrettyPrinter()
                  .writeValue(new File(FILE_PATH), appointments);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int count(){
        return appointments.size();
    }
}
