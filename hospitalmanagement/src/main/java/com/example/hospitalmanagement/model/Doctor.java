package com.example.hospitalmanagement.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Doctor {
 @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
      public int getId() {
    return id;
}
 public void setId(int id) {
    this.id = id;
 }
      private String name;
      public String getName() {
        return name;
    }
      public void setName(String name) {
          this.name = name;
      }
        private String speciality;
      public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }
     public String getSpeciality() {
          return speciality;
      }
    
      public Doctor(int id, String name, String speciality) {
        this.id = id;
        this.name = name;
        this.speciality = speciality;
    }
      public Doctor() {

    }
     
}
