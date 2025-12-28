package com.codegnan.entity;

import jakarta.persistence.Entity;

@Entity
public class Doctor extends Person {

    private String specialization;
    private String department;

    public Doctor() {}

    public Doctor(String name, String email, String mobile, String gender, 
                  String specialization, String department) {
        super(name, email, mobile, gender);
        this.specialization = specialization;
        this.department = department;
    }

    // Getters & Setters
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    @Override
    public String toString() {
        return "Doctor [" + super.toString() + ", specialization=" + specialization +
               ", department=" + department + "]";
    }
}
