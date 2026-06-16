package com.example.hospitalmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.hospitalmanagement.model.Appointment;
import com.example.hospitalmanagement.model.Patient;
import com.example.hospitalmanagement.repository.AppointmentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
@Service
public class AppointmentService {
@Autowired
AppointmentRepository appointmentRepository;

public Page<Appointment> getAllappointment(int page,int size) {

    return appointmentRepository.findAll(PageRequest.of(page, size));
}

public Appointment createappointment( Appointment appointment) {
   
    
    return appointmentRepository.save(appointment);
}


public Appointment getappointmentbyId(int id){
   return appointmentRepository.findById(id).orElse(null);
}
@DeleteMapping("/{id}")
public void deleteappointmentbyId(@PathVariable int id){
    appointmentRepository.deleteById(id);
}
@PutMapping("/{id}")
public Appointment putappointmentbyId(int id, Appointment appointment) {
  Appointment existingAppointment =
            appointmentRepository.findById(id).orElse(null);

    if (existingAppointment != null) {

        existingAppointment.setPatientId(appointment.getPatientId());
        existingAppointment.setDoctorId(appointment.getDoctorId());
        existingAppointment.setDate(appointment.getDate());

        return appointmentRepository.save(existingAppointment);
    } else {
        return null;
    }
}
}


