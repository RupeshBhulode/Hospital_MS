package hos.demo.service;

import hos.demo.dto.LoginResponse;

import hos.demo.model.User;
import hos.demo.repo.UserRepository;
//import hos.demo.repository.UserJsonRepository;
import org.springframework.stereotype.Service;

//UserRepository

@Service
public class AuthService {

    private final UserRepository userRepo;

    public AuthService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public LoginResponse login(String email, String password) {

        for (User user : userRepo.findAll()) {
            if (user.getEmail().equals(email)
                    && user.getPassword().equals(password)) {

                return new LoginResponse(
                        
                        user.getRole()
                );
            }
        }
        return null;
    }
}
