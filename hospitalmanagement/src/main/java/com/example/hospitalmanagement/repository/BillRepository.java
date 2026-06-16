package com.example.hospitalmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hospitalmanagement.model.Bill;


public interface BillRepository extends JpaRepository<Bill,Integer>{

}
