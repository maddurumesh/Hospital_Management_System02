package com.codegnan.repo;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codegnan.entity.Appointment;
import com.codegnan.entity.Doctor;
import com.codegnan.entity.Patient;

public interface AppointmentRepo extends JpaRepository<Appointment, Integer> {

    // Check if doctor is free
    boolean existsByDoctorAndAppointmentDateTime(Doctor doctor, LocalDateTime appointmentDateTime);

    // Get all appointments of a doctor
    List<Appointment> findAllByDoctorOrderByAppointmentDateTimeAsc(Doctor doctor);

    // Get all appointments of a patient
    List<Appointment> findAllByPatientOrderByAppointmentDateTimeDesc(Patient patient);

    // Get doctor's appointments in date range
    List<Appointment> findAllByDoctorAndAppointmentDateTimeBetween(Doctor doctor,
                                                                    LocalDateTime start,
                                                                    LocalDateTime end);

}
