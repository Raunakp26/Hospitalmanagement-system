package com.example.hospitalmanagement.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hospitalmanagement.model.Doctor;
import com.example.hospitalmanagement.repository.DoctorRepository;
import com.example.hospitalmanagement.service.DoctorService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {
    @Autowired
    DoctorService doctorservice;
@GetMapping()
public Page<Doctor> getallDoctor(@RequestParam int page,
        @RequestParam int size)  {
    return doctorservice.getallDoctor(page,size);
}
@PostMapping()
public Doctor createDoctor(@RequestBody Doctor doctor) {
    //TODO: process POST request
    
    return doctorservice.createDoctor(doctor);
}
@GetMapping("/{id}")
public Doctor findDoctorbyid(@PathVariable int id ) {
    return doctorservice.findDoctorbyid(id);
}
@DeleteMapping("/{id}")
public void deleteDoctorbyId(@PathVariable int id) {
    doctorservice.deleteDoctorbyId(id);
}   

@PutMapping("/{id}")
public Doctor putDoctorbyId(@PathVariable int id,@RequestBody Doctor doctor) {
return doctorservice.putDoctorbyId(id,doctor);
}
}
