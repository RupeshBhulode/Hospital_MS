package hos.demo.service;

import hos.demo.dto.AppointmentByDoctor;
import hos.demo.dto.AppointmentCancel;
import hos.demo.dto.AppointmentCountByDay;
import hos.demo.dto.AppointmentCreationRequest;
import hos.demo.dto.AppointmentCreationResponse;
import hos.demo.dto.AppointmentListByHeadResponse;
import hos.demo.dto.AppointmentListByPatients;
import hos.demo.dto.AppointmentListResponse;
import hos.demo.dto.AppointmentToday;
import hos.demo.model.Appointment;
import hos.demo.model.Hospital;
import hos.demo.model.Patient;
import hos.demo.model.User;
import hos.demo.repo.UserRepository;
import hos.demo.repo.PatientRepository;
import hos.demo.repo.HospitalRepository;
import hos.demo.repo.AppointmentRepository;
//import hos.demo.repository.AppointmentJsonRepository;
//import hos.demo.repository.HospitalJsonRepository;
//import hos.demo.repository.PatientJsonRepository;
//import hos.demo.repository.UserJsonRepository;


import org.springframework.stereotype.Service;

//import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepo;
    private final HospitalRepository hospitalRepo;
    private final PatientRepository patientRepo;
    private final UserRepository userRepo;

    public AppointmentService(AppointmentRepository appointmentRepo,
            HospitalRepository hospitalRepo, PatientRepository patientRepo, UserRepository userRepo) {
        this.appointmentRepo = appointmentRepo;
        this.hospitalRepo = hospitalRepo;
        this.patientRepo = patientRepo;
        this.userRepo = userRepo;

    }

    public AppointmentCreationResponse createAppointment(int patientId, AppointmentCreationRequest appointment) {

        List<Appointment> appointments = appointmentRepo.findAll();

        int nextId = appointments.size() + 1;
        Appointment a = new Appointment();
        a.setAppointment_id(nextId);
        a.setPatient_id(patientId);
        a.setDoctor_id(appointment.getDoctor_id());
        a.setHospital_id(appointment.getHospital_id());
        a.setAppointment_date(LocalDate.parse(appointment.getDate()));
        a.setAppointment_time(LocalTime.parse(appointment.getTime()));

        a.setStatus("PENDING");
        a.setCreated_at(LocalDateTime.now());

        appointmentRepo.save(a);

        List<Hospital> hospitals = hospitalRepo.findAll();
        String hospitalName = "Unknown";
        for (Hospital h : hospitals) {
            if (h.getId() == a.getHospital_id()) {
                hospitalName = h.getName();
                break;
            }
        }

        List<User> users = userRepo.findAll();
        String doctorName = "Unknown";

        for (User u : users) {
            if ("DOCTOR".equals(u.getRole()) && u.getDoctor_id() == a.getDoctor_id()) {
                doctorName = u.getName();
            }
        }

        return new AppointmentCreationResponse(hospitalName, doctorName, a.getAppointment_date(),
                a.getAppointment_time(), a.getStatus());

    }

    public List<AppointmentListResponse> getAllAppointments() {
        List<Appointment> appointments = appointmentRepo.findAll();
        List<Hospital> hospitals = hospitalRepo.findAll();
        List<User> users = userRepo.findAll();
        List<Patient> patients = patientRepo.findAll();
        List<AppointmentListResponse> al = new ArrayList<>();

        for (Appointment a : appointments) {

            String patientName = "Unknown";
            String doctorName = "Unknown";
            String hospitalName = "Unknown";

            for (Patient p : patients) {
                if (p.getPatient_id() == a.getPatient_id()) {
                    patientName = p.getName();
                    break;
                }
            }

            for (Hospital h : hospitals) {
                if (h.getId() == a.getHospital_id()) {
                    hospitalName = h.getName();
                    break;
                }
            }

            for (User u : users) {
                if ("DOCTOR".equals(u.getRole()) &&
                        u.getDoctor_id() == a.getDoctor_id()) {
                    doctorName = u.getName();
                    break;
                }
            }

            AppointmentListResponse dto = new AppointmentListResponse(
                    a.getAppointment_id(),
                    a.getAppointment_date(),
                    a.getAppointment_time(),
                    doctorName,
                    hospitalName,
                    patientName,
                    a.getStatus());

            al.add(dto);
        }

        return al;

    }

    public List<AppointmentListByHeadResponse> getAppointmentsByHospital(int hospitalId) {

        List<Appointment> appointments = appointmentRepo.findAll();
        List<Patient> patients = patientRepo.findAll();
        List<User> users = userRepo.findAll();
        List<Appointment> r_as = new ArrayList<>();

        for (Appointment a : appointments) {
            if (a.getHospital_id() == hospitalId) {
                r_as.add(a);
            }
        }

        List<AppointmentListByHeadResponse> result = new ArrayList<>();

        for (Appointment a : r_as) {
            String doctorName = "Unknown";
            String patientName = "UnKnown";
            for (User u : users) {
                if ("DOCTOR".equals(u.getRole()) && a.getDoctor_id() == u.getDoctor_id()) {
                    doctorName = u.getName();
                    break;
                }
            }

            for (Patient p : patients) {
                if (p.getPatient_id() == a.getPatient_id()) {
                    patientName = p.getName();
                    break;
                }
            }

            AppointmentListByHeadResponse dto = new AppointmentListByHeadResponse(
                    a.getAppointment_id(),
                    a.getAppointment_date(),
                    a.getAppointment_time(),
                    doctorName,
                    patientName,
                    a.getStatus());

            result.add(dto);

        }

        return result;

    }

    public List<AppointmentByDoctor> getAppointmentsByDoctor(int doctorId) {
        List<Appointment> appointments = appointmentRepo.findAll();
        List<AppointmentByDoctor> abd = new ArrayList<>();
        List<Patient> patients = patientRepo.findAll();

        for (Appointment a : appointments) {
            String patientName = "Unknown";
            for (Patient p : patients) {
                if (a.getPatient_id() == p.getPatient_id()) {
                    patientName = p.getName();
                    break;
                }
            }

            if (a.getDoctor_id() == doctorId) {
                AppointmentByDoctor dto = new AppointmentByDoctor(a.getAppointment_id(), patientName,
                        a.getAppointment_date(), a.getAppointment_time(), a.getStatus());
                abd.add(dto);
            }
        }

        return abd;
    }

    public AppointmentByDoctor updateStatusByDoctor(
            int doctorId,
            int appointmentId,
            String newStatus) {

        List<Appointment> appointments = appointmentRepo.findAll();
        List<Patient> patients = patientRepo.findAll();

        for (Appointment a : appointments) {

            if (a.getAppointment_id() == appointmentId
                    && a.getDoctor_id() == doctorId) {

                // status validation
                if (!isValidStatusTransition(a.getStatus(), newStatus)) {
                    throw new RuntimeException("Invalid status transition");
                }

                a.setStatus(newStatus);
                appointmentRepo.saveAll(appointments);

                String patientName = "Unkown";
                for (Patient p : patients) {
                    if (p.getPatient_id() == a.getPatient_id()) {
                        patientName = p.getName();
                    }
                }

                return new AppointmentByDoctor(a.getAppointment_id(), patientName, a.getAppointment_date(),
                        a.getAppointment_time(), a.getStatus());
            }
        }

        throw new RuntimeException("Appointment not found for this doctor");
    }

    private boolean isValidStatusTransition(String current, String next) {

        if ("PENDING".equals(current) && "BOOKED".equals(next))
            return true;
        if ("BOOKED".equals(current) && "COMPLETED".equals(next))
            return true;

        return false;
    }

    public AppointmentCancel cancelAppointmentByPatient(int patientId, int appointmentId) {
        List<Appointment> appointments = appointmentRepo.findAll();
        List<Hospital> hospitals = hospitalRepo.findAll();
        List<User> users = userRepo.findAll();
        Appointment aa = null;
        for (Appointment a : appointments) {
            if (a.getAppointment_id() == appointmentId && a.getPatient_id() == patientId) {

                if ("COMPLETED".equals(a.getStatus())) {
                    throw new RuntimeException("Completed appointment cannot be cancelled");
                }

                a.setStatus("CANCELLED");
                appointmentRepo.saveAll(appointments);
                aa = a;
            }
        }
        if (aa == null) {
            throw new RuntimeException("Appointment not found for this patient");
        }

        String hospitalName = "Unknown";

        for (Hospital h : hospitals) {
            if (h.getId() == aa.getHospital_id()) {
                hospitalName = h.getName();
                break;
            }
        }

        String doctorName = "Unknown";
        for (User u : users) {
            if ("DOCTOR".equals(u.getRole()) && (u.getDoctor_id() == aa.getDoctor_id())) {
                doctorName = u.getName();
                break;
            }
        }

        return new AppointmentCancel(hospitalName, doctorName, aa.getAppointment_date(), aa.getAppointment_time(),
                aa.getStatus());

        // throw new RuntimeException("Appointment not found for this patient");
    }

    public List<AppointmentListByPatients> getAppointmentsByPatient(int patientId) {

        List<Appointment> appointments = appointmentRepo.findAll();
        List<Hospital> hospitals = hospitalRepo.findAll();
        List<User> users = userRepo.findAll();
        List<AppointmentListByPatients> result = new ArrayList<>();

        // map hospital id with hospital name .
        // hospital_id-> hospital_name

        Map<Integer, String> hospitalMap = new HashMap<>();

        for (Hospital h : hospitals) {
            hospitalMap.put(h.getId(), h.getName());
        }

        // docotr_id -. doctor_name

        Map<Integer, String> doctorMap = new HashMap<>();
        for (User u : users) {
            if ("DOCTOR".equals(u.getRole())) {
                doctorMap.put(u.getDoctor_id(), u.getName());
            }
        }

        for (Appointment a : appointments) {
            if (a.getPatient_id() == patientId) {
                String doctorName = doctorMap.getOrDefault(a.getDoctor_id(), "Unknown");
                String hospitalName = hospitalMap.getOrDefault(a.getHospital_id(), "Unknown");

                result.add(new AppointmentListByPatients(a.getAppointment_id(), doctorName, hospitalName,
                        a.getAppointment_date(),
                        a.getAppointment_time(), a.getStatus()));
            }
        }

        return result;

    }

    public int getCountAppointments() {
        return (int)appointmentRepo.count();
    }

    public List<AppointmentCountByDay> getAppointmentCountsByWeek() {
        List<Appointment> appointments = appointmentRepo.findAll();
        List<AppointmentCountByDay> result = new ArrayList<>();

        LocalDate today = LocalDate.now();
       // DayOfWeek todayDayOfWeek = today.getDayOfWeek();

        // Calculate the start date (last occurrence of today's day of week)
        LocalDate startDate = today.minusWeeks(1);

        // Create a map to count appointments by date
        Map<LocalDate, Integer> countMap = new HashMap<>();

        // Initialize all 7 days with 0 count
        for (int i = 0; i <= 7; i++) {
            LocalDate date = startDate.plusDays(i);
            countMap.put(date, 0);
        }

        // Count appointments for each day
        for (Appointment a : appointments) {
            LocalDate appointmentDate = a.getAppointment_date();
            if (!appointmentDate.isBefore(startDate) && !appointmentDate.isAfter(today)) {
                countMap.put(appointmentDate, countMap.getOrDefault(appointmentDate, 0) + 1);
            }
        }

        // Build the result list
        for (int i = 0; i <= 7; i++) {
            LocalDate date = startDate.plusDays(i);
            String dayName = date.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
            int count = countMap.getOrDefault(date, 0);

            result.add(new AppointmentCountByDay(dayName, date.toString(), count));
        }

        return result;
    }

    public List<AppointmentToday> appointmentToday() {
        List<Appointment> appointments = appointmentRepo.findAll();
        List<Hospital> hospitals = hospitalRepo.findAll();
        List<Patient> patients = patientRepo.findAll();
        List<User> users = userRepo.findAll();

        List<Appointment> required_appointments = new ArrayList<>();
        LocalDate today = LocalDate.now();

        for (Appointment a : appointments) {
            if (a.getAppointment_date().equals(today)) {
                required_appointments.add(a);
            }
        }

        HashMap<Integer, String> Hospital_map = new HashMap<>();
        for (Hospital h : hospitals) {
            Hospital_map.put(h.getId(), h.getName());
        }

        HashMap<Integer, String> Patient_map = new HashMap<>();
        for (Patient p : patients) {
            Patient_map.put(p.getPatient_id(), p.getName());
        }

        HashMap<Integer, String> Doctor_map = new HashMap<>();
        for (User u : users) {
            if ("DOCTOR".equals(u.getRole())) {
                Doctor_map.put(u.getDoctor_id(), u.getName());
            }

        }

        List<AppointmentToday> appointmentToday = new ArrayList<>();

        for (Appointment a : required_appointments) {
            String Dr = Doctor_map.get(a.getDoctor_id());
            String Pa = Patient_map.get(a.getPatient_id());
            String ha = Hospital_map.get(a.getHospital_id());
            LocalTime t = a.getAppointment_time();
            String status = a.getStatus();

            appointmentToday.add(new AppointmentToday(Dr, Pa, ha, t, status));

        }

        return appointmentToday;

    }

}
