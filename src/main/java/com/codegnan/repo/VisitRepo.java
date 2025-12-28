package com.codegnan.repo;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.codegnan.entity.Doctor;
import com.codegnan.entity.Patient;
import com.codegnan.entity.Visit;

@Repository
public interface VisitRepo extends JpaRepository<Visit, Integer> {

    List<Visit> findAllByPatient(Patient patient);

    List<Visit> findAllByDoctor(Doctor doctor);

    @Query("SELECT v FROM Visit v WHERE v.patient = :patient AND v.date BETWEEN :fromDate AND :toDate")
    List<Visit> findAllByPatientBetweenDates(@Param("patient") Patient patient,
                                             @Param("fromDate") Date fromDate,
                                             @Param("toDate") Date toDate);
    
    // Or this (if your field names are correct)
    // List<Visit> findAllByPatientAndDateBetween(Patient patient, Date fromDate, Date toDate);
}
