package com.example.hospitalmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hospitalmanagement.model.Appointment;


public interface AppointmentRepository extends JpaRepository<Appointment,Integer> {

}
