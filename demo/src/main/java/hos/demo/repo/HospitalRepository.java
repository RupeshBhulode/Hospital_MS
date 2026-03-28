package hos.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import hos.demo.model.Hospital;

public interface HospitalRepository extends JpaRepository<Hospital, Integer> {
    
}
