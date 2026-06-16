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

import com.example.hospitalmanagement.model.Bill;
import com.example.hospitalmanagement.service.BillService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestParam;
@RestController
@RequestMapping("/api/v1/bills")
public class BillController {
    @Autowired
    BillService billService;
@GetMapping
public Page<Bill> getAllbill(@RequestParam int page,
        @RequestParam int size) {

    return billService.getAllbill(page,size);
}
@PostMapping()
public Bill createBill(@RequestBody Bill bill) {
   
    
    return billService.createBill(bill);
}

@GetMapping("/{id}")
public Bill getBillbyId(@PathVariable int id){
    return billService.getBillbyId(id);
}
@DeleteMapping("/{id}")
public void deleteBillbyId(@PathVariable int id){
   billService.deleteBillbyId(id);
}
@PutMapping("/{id}")
public Bill putBillbyId(@PathVariable int id,@RequestBody Bill bill) {
return billService.putBillbyId(id, bill);
}
}
