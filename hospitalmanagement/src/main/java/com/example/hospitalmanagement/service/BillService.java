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
import com.example.hospitalmanagement.model.Bill;
import com.example.hospitalmanagement.repository.BillRepository;

@Service
public class BillService {
    @Autowired
    BillRepository billRepository;
public Page<Bill> getAllbill(int page,int size) {

    return billRepository.findAll(PageRequest.of(page, size));
}

public Bill createBill( Bill bill) {
   
    
    return billRepository.save(bill);
}

@GetMapping("/{id}")
public Bill getBillbyId( int id){
    return billRepository.findById(id).orElse(null);
}

public void deleteBillbyId( int id){
  billRepository.deleteById(id);
}
public Bill putBillbyId(int id, Bill bill) {
 Bill existingBill = billRepository.findById(id).orElse(null);

    if (existingBill != null) {
        existingBill.setPatientId(bill.getPatientId());
        existingBill.setAmount(bill.getAmount());
        existingBill.setStatus(bill.getStatus());

        return billRepository.save(existingBill);
    } else {
        return null;
    }
}
}
