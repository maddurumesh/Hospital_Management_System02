package com.codegnan.entity;

import jakarta.persistence.Entity;

@Entity
public class Patient extends Person {

    private String disease;
    private String roomNumber;

    public Patient() {}

    public Patient(String name, String email, String mobile, String gender, 
                   String disease, String roomNumber) {
        super(name, email, mobile, gender);
        this.disease = disease;
        this.roomNumber = roomNumber;
    }

    // Getters & Setters
    public String getDisease() { return disease; }
    public void setDisease(String disease) { this.disease = disease; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    @Override
    public String toString() {
        return "Patient [" + super.toString() + ", disease=" + disease + 
               ", roomNumber=" + roomNumber + "]";
    }
}
