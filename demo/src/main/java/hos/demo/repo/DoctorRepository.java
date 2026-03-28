package hos.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import hos.demo.model.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor,Integer> {
    
}
