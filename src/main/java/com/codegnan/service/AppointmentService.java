package com.codegnan.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.codegnan.entity.Appointment;
import com.codegnan.entity.Doctor;
import com.codegnan.entity.Patient;
import com.codegnan.exception.InvalidAppointmentException;
import com.codegnan.exception.InvalidDoctorIdException;
import com.codegnan.exception.InvalidPatientIdException;
import com.codegnan.repo.AppointmentRepo;
import com.codegnan.repo.DoctorRepo;
import com.codegnan.repo.PatientRepo;

@Service
public class AppointmentService {

    private final AppointmentRepo appointmentRepo;
    private final DoctorRepo doctorRepo;
    private final PatientRepo patientRepo;

    public AppointmentService(AppointmentRepo appointmentRepo,
                              DoctorRepo doctorRepo,
                              PatientRepo patientRepo) {
        this.appointmentRepo = appointmentRepo;
        this.doctorRepo = doctorRepo;
        this.patientRepo = patientRepo;
    }

    // -----------------------------------------------------
    // SCHEDULE APPOINTMENT
    // -----------------------------------------------------
    @Transactional
    public Appointment scheduleAppointment(Integer patientId,
                                           Integer doctorId,
                                           LocalDateTime appointmentDateTime,
                                           String notes)
            throws InvalidPatientIdException, InvalidDoctorIdException {

        // Validate Patient
        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() ->
                        new InvalidPatientIdException("Invalid Patient ID: " + patientId));

        // Validate Doctor
        Doctor doctor = doctorRepo.findById(doctorId)
                .orElseThrow(() ->
                        new InvalidDoctorIdException("Invalid Doctor ID: " + doctorId));

        // Check doctor availability
        if (appointmentRepo.existsByDoctorAndAppointmentDateTime(doctor, appointmentDateTime)) {
            throw new InvalidAppointmentException(
                    "Doctor is not available at " + appointmentDateTime
            );
        }

        // Create new appointment
        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDateTime(appointmentDateTime);
        appointment.setNotes(notes);
        appointment.setStatus("SCHEDULED");

        return appointmentRepo.save(appointment);
    }

    // -----------------------------------------------------
    // GET APPOINTMENTS OF A DOCTOR
    // -----------------------------------------------------
    public List<Appointment> getAppointmentsByDoctor(Integer doctorId)
            throws InvalidDoctorIdException {

        Doctor doctor = doctorRepo.findById(doctorId)
                .orElseThrow(() ->
                        new InvalidDoctorIdException("Invalid Doctor ID: " + doctorId));

        return appointmentRepo.findAllByDoctorOrderByAppointmentDateTimeAsc(doctor);
    }

    // -----------------------------------------------------
    // GET APPOINTMENTS OF A PATIENT
    // -----------------------------------------------------
    public List<Appointment> getAppointmentsByPatient(Integer patientId)
            throws InvalidPatientIdException {

        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() ->
                        new InvalidPatientIdException("Invalid Patient ID: " + patientId));

        return appointmentRepo.findAllByPatientOrderByAppointmentDateTimeDesc(patient);
    }

    // -----------------------------------------------------
    // GET DOCTOR APPOINTMENTS IN DATE RANGE
    // -----------------------------------------------------
    public List<Appointment> getAppointmentsByDoctorBetween(Integer doctorId,
                                                            LocalDateTime from,
                                                            LocalDateTime to)
            throws InvalidDoctorIdException {

        Doctor doctor = doctorRepo.findById(doctorId)
                .orElseThrow(() ->
                        new InvalidDoctorIdException("Invalid Doctor ID: " + doctorId));

        return appointmentRepo.findAllByDoctorAndAppointmentDateTimeBetween(doctor, from, to);
    }

    // -----------------------------------------------------
    // CANCEL APPOINTMENT
    // -----------------------------------------------------
    public Appointment cancelAppointment(Integer appointmentId) {

        Appointment appt = appointmentRepo.findById(appointmentId)
                .orElseThrow(() ->
                        new InvalidAppointmentException("Appointment ID " + appointmentId + " not found"));

        appt.setStatus("CANCELLED");

        return appointmentRepo.save(appt);
    }
}
