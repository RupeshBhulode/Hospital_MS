package hos.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import hos.demo.model.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer> {

}
