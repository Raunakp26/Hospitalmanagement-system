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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import com.example.hospitalmanagement.model.Doctor;
import com.example.hospitalmanagement.repository.DoctorRepository;
@Service
public class DoctorService {
    @Autowired
    DoctorRepository doctorRepository;
public Page<Doctor> getallDoctor(int page,int size) {
    return doctorRepository.findAll(PageRequest.of(page, size));
}

public Doctor createDoctor( Doctor doctor) {
    
    return doctorRepository.save(doctor);
}

public Doctor findDoctorbyid( int id ) {
   return doctorRepository.findById(id).orElse(null);
}

public void deleteDoctorbyId(int id) {
  doctorRepository.deleteById(id);
}   


public Doctor putDoctorbyId(int id, Doctor doctor) {
   Doctor existingDoctor = doctorRepository.findById(id).orElse(null);

    if (existingDoctor != null) {
        existingDoctor.setName(doctor.getName());
        existingDoctor.setSpeciality(doctor.getSpeciality());

        return doctorRepository.save(existingDoctor);
    } else {
        return null;
    }
}
}



