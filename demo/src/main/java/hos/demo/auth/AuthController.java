package hos.demo.auth;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import hos.demo.dto.PatientRegisterRequest;
import hos.demo.model.User;
//import hos.demo.repository.UserJsonRepository;

import hos.demo.repo.UserRepository;

import hos.demo.service.PatientRegistrationService;

@RestController
public class AuthController {
    private final UserRepository userJsonRepository;
    private final PatientRegistrationService ps;

    public AuthController(UserRepository userJsonRepository, PatientRegistrationService ps) {
        this.userJsonRepository = userJsonRepository;
        this.ps = ps;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest r) {

        List<User> users = userJsonRepository.findAll();

        for (User u : users) {
            if (u.getEmail().equals(r.getEmail())
                    && u.getPassword().equals(r.getPassword())) {

                int ids = 0;

                switch (u.getRole()) {
                    case "HEAD_DOCTOR":
                        ids = u.getHead_id();
                        break;

                    case "DOCTOR":
                        ids = u.getDoctor_id();
                        break;

                    case "PATIENT":
                        ids = u.getPatient_id();
                        break;
                    case "ADMIN":
                        ids = u.getId();
                        break;
                }

                String token = JwtUtil.generateToken(
                        u.getEmail(),
                        u.getRole(),
                        ids);

                // âœ… Return JSON
                Map<String, String> response = new HashMap<>();
                response.put("token", token);

                return ResponseEntity.ok(response);
            }
        }

        // âŒ Invalid credentials
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body("Invalid username or password");
    }

    @PostMapping("/register")
    public String register(@RequestBody PatientRegisterRequest request) {
        return ps.registerPatient(request);
    }

}