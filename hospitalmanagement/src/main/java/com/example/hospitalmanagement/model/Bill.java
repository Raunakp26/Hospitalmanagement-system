package com.example.hospitalmanagement.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Bill {
@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int patientId;
    private int amount;
     private String status;
    public int getPatientId() {
        return patientId;
    }
    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }
   
    public Bill(int id, int patientId, int amount, String status) {
        this.id = id;
        this.patientId = patientId;
        this.amount = amount;
        this.status = status;
    }
    public Bill() {
    }
         public int getId() {
    return id;
}
 public void setId(int id) {
    this.id = id;
 }
 public int getAmount() {
    return amount;
 }
 public void setAmount(int amount) {
    this.amount = amount;
 }
 public String getStatus() {
    return status;
 }
 public void setStatus(String status) {
    this.status = status;
 }
}
