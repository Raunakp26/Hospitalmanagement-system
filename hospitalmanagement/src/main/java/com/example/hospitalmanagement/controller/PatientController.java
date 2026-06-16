package com.example.hospitalmanagement.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hospitalmanagement.model.Patient;
import com.example.hospitalmanagement.service.PatientService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
@RequestMapping("/api/v1/patients")//it is the path use hoga har endpoint ke age iss class ke
public class PatientController {
    @Autowired
    PatientService patientService;
    

@GetMapping
public Page<Patient> getAllpatient(@RequestParam int page,
        @RequestParam int size) {
 
    return patientService.getAllpatient(page,size);
}
@PostMapping()
public Patient createPatient(@RequestBody Patient patient) {
   
    System.out.println(patient.getName());

    return patientService.createPatient(patient);
}

@GetMapping("/{id}")
public Patient getPatientbyId(@PathVariable int id){
    return patientService.getPatientbyId(id);
}
@DeleteMapping("/{id}")
public void deletePatientbyId(@PathVariable int id){
   patientService.deletePatientbyId(id);
}
@PutMapping("/{id}")
public Patient putPatientbyId(@PathVariable int id,@RequestBody Patient patient) {
return patientService.putPatientbyId(id,patient);
}
}