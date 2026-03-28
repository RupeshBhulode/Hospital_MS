package hos.demo.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import hos.demo.model.User;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Repository
public class UserJsonRepository {

    private static final String FILE_PATH = System.getProperty("user.dir") + "/data/users.json";

    private List<User> users = new ArrayList<>();
    private final ObjectMapper mapper = new ObjectMapper();

    @PostConstruct
    public void loadUsers() {
        try {
            File file = new File(FILE_PATH);
            System.out.println("User JSON path: " + file.getAbsolutePath());

            if (file.exists()) {
                users = mapper.readValue(
                        file,
                        new TypeReference<List<User>>() {
                        });
            } else {
                file.getParentFile().mkdirs();
                mapper.writeValue(file, users);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<User> findAll() {
        return users;
    }

    public void saveAll(List<User> users) {
        try {
            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File(FILE_PATH), users);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
