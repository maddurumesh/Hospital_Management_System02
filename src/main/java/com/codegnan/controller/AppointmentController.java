package com.codegnan.controller;

import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.codegnan.entity.Appointment;
import com.codegnan.exception.InvalidDoctorIdException;
import com.codegnan.exception.InvalidPatientIdException;
import com.codegnan.service.AppointmentService;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    // -------------------------------------------------
    // SCHEDULE APPOINTMENT (NO DTO)
    // -------------------------------------------------
    @PostMapping("/schedule")
    public ResponseEntity<Appointment> scheduleAppointment(
            @RequestParam Integer patientId,
            @RequestParam Integer doctorId,
            @RequestParam String dateTime,   // Example: 2025-12-11T10:30
            @RequestParam(required = false) String notes
    ) throws InvalidPatientIdException, InvalidDoctorIdException {

        LocalDateTime dt = LocalDateTime.parse(dateTime);

        Appointment appointment = appointmentService
                .scheduleAppointment(patientId, doctorId, dt, notes);

        return ResponseEntity.ok(appointment);
    }

    // -------------------------------------------------
    // GET APPOINTMENTS BY DOCTOR
    // -------------------------------------------------
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<?> getByDoctor(@PathVariable Integer doctorId)
            throws InvalidDoctorIdException {

        return ResponseEntity.ok(appointmentService.getAppointmentsByDoctor(doctorId));
    }

    // -------------------------------------------------
    // GET APPOINTMENTS BY PATIENT
    // -------------------------------------------------
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<?> getByPatient(@PathVariable Integer patientId)
            throws InvalidPatientIdException {

        return ResponseEntity.ok(appointmentService.getAppointmentsByPatient(patientId));
    }

    // -------------------------------------------------
    // CANCEL APPOINTMENT
    // -------------------------------------------------
    @PutMapping("/cancel/{appointmentId}")
    public ResponseEntity<?> cancel(@PathVariable Integer appointmentId) {

        return ResponseEntity.ok(appointmentService.cancelAppointment(appointmentId));
    }
}
