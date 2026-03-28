package hos.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import hos.demo.model.User;

public interface UserRepository extends JpaRepository<User,Integer>{
    
}

// save() 
// findById()
// findAll()
// deleteById()
// count()
// pagination
// sorting