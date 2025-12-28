package com.codegnan.controller;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.codegnan.entity.Doctor;
import com.codegnan.entity.Visit;
import com.codegnan.exception.InvalidDoctorIdException;
import com.codegnan.service.DoctorService;
import com.codegnan.service.VisitService;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/doctors")
public class DoctorController {
    private final DoctorService doctorService;
    private final VisitService visitService;
    public DoctorController(DoctorService doctorService, VisitService visitService) {
        this.doctorService = doctorService;
        this.visitService = visitService;
    }

    @GetMapping("")
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        List<Doctor> doctors = doctorService.findAllDoctors();
        return new ResponseEntity<>(doctors, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable int id) throws InvalidDoctorIdException {
        Doctor doctor = doctorService.findDoctorById(id);
        return new ResponseEntity<>(doctor, HttpStatus.OK);
    }
     @GetMapping("/{id}/visits")
    public ResponseEntity<List<Visit>> getVisitsByDoctor(@PathVariable int id) throws InvalidDoctorIdException {
        Doctor doctor = doctorService.findDoctorById(id);
        List<Visit> visits = visitService.findVisitsByDoctor(doctor);
        return new ResponseEntity<>(visits, HttpStatus.OK);
    }

    @PostMapping("")
    public ResponseEntity<Doctor> addDoctor(@RequestBody Doctor doctor) {
        Doctor saved = doctorService.hireDoctor(doctor);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable int id, @RequestBody Doctor doctor)
            throws InvalidDoctorIdException {
        if (id != doctor.getId()) {
            throw new InvalidDoctorIdException("Doctor ID mismatch");
        }
        doctorService.updateDoctor(doctor);
        return new ResponseEntity<>(doctor, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Doctor> deleteDoctor(@PathVariable int id) throws InvalidDoctorIdException {
        Doctor deleted = doctorService.deleteDoctor(id);
        return new ResponseEntity<>(deleted, HttpStatus.OK);
    }
}
