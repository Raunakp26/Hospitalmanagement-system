package com.example.hospitalmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hospitalmanagement.model.Appointment;
import com.example.hospitalmanagement.model.Patient;
import com.example.hospitalmanagement.service.AppointmentService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestParam;
@RestController
@RequestMapping("/api/v1/appointments")
public class AppiontmentController {
@Autowired
AppointmentService appointmentService;
@GetMapping
public Page<Appointment> getAllappointment(@RequestParam int page,
        @RequestParam int size) {
 
    return appointmentService.getAllappointment(page,size);
}
@PostMapping()
public Appointment createappointment(@RequestBody Appointment appointment) {
   return appointmentService.createappointment(appointment);
    
    
}

@GetMapping("/{id}")
public Appointment getappointmentbyId(@PathVariable int id){
    return appointmentService.getappointmentbyId(id);
}
@DeleteMapping("/{id}")
public void deleteappointmentbyId(@PathVariable int id){
   appointmentService.deleteappointmentbyId(id);
}
@PutMapping("/{id}")
public Appointment putappointmentbyId(@PathVariable int id,@RequestBody Appointment appointment) {
return appointmentService.putappointmentbyId(id, appointment);
}
}
