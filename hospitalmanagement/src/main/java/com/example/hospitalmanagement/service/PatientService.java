package com.example.hospitalmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.hospitalmanagement.model.Patient;
import com.example.hospitalmanagement.repository.PatientRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
@Service
public class PatientService {
    @Autowired
    PatientRepository patientRepository;
     public Page<Patient> getAllpatient(int page,int size) {
 return patientRepository.findAll(PageRequest.of(page, size));
}

public Patient createPatient( Patient patient) {
   
    
    return patientRepository.save(patient);
}


public Patient getPatientbyId(int id){
   
    return patientRepository.findById(id).orElse(null);

}

public void deletePatientbyId( int id){
   patientRepository.deleteById(id);
}

public Patient putPatientbyId(int id, Patient patient) {
    Patient existingPatient = patientRepository.findById(id).orElse(null);

    if (existingPatient != null) {
        existingPatient.setName(patient.getName());
        existingPatient.setGender(patient.getGender());
        existingPatient.setAge(patient.getAge());
        

        return patientRepository.save(existingPatient);
    } else {
        return null;
    }
}

}
