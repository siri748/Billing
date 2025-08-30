package com.example.user.Contollers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.user.Entites.Billing;
import com.example.user.Services.BillingService;

@RestController
@RequestMapping("/api/billing")
public class BillingController {

    private final BillingService billingService;

    public BillingController(BillingService billingService) {
        this.billingService = billingService;
    }

    @PostMapping
    public Billing createBill(@RequestBody Billing billing) {
    	System.out.println("Creating bill for patient " + billing.getPatientId());
        
        // Save the bill
        Billing createdBill = billingService.createBill(billing);
        
        // Format the billingDate to only return the date part
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = createdBill.getBillingDate().format(formatter);
        
        // Set the formatted date back to the object or in response
        System.out.println("Formatted Billing Date: " + formattedDate);
        
        // Return the created bill with the formatted date
        createdBill.setBillingDate(LocalDate.parse(formattedDate));
        return createdBill;
    }

    @GetMapping("/{id}")
    public Billing getBillById(@PathVariable Long id) {
        return billingService.getBillById(id);
    }

    @GetMapping("/patient/{patientId}")
    public List<Billing> getBillsByPatient(@PathVariable Long patientId) {
        return billingService.getBillsByPatient(patientId);
    }

    @GetMapping("/appointment/{appointmentId}")
    public List<Billing> getBillsByAppointment(@PathVariable Long appointmentId) {
        return billingService.getBillsByAppointment(appointmentId);
    }

    @GetMapping
    public List<Billing> getAllBills() {
        return billingService.getAllBills();
    }

    @PutMapping("/{id}/status/{status}")
    public Billing updateBillStatus(@PathVariable Long id, @PathVariable String status) {
        return billingService.updateBillStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public void deleteBill(@PathVariable Long id) {
        billingService.deleteBill(id);
    }
}