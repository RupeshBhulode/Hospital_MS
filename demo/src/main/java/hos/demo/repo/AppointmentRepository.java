package hos.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import hos.demo.model.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment , Integer>{
    
}
