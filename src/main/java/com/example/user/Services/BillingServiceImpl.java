package com.example.user.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.user.Entites.Billing;
import com.example.user.Reposirty.BillingRepository;

@Service
public class BillingServiceImpl implements BillingService {

    private final BillingRepository billingRepository;

    public BillingServiceImpl(BillingRepository billingRepository) {
        this.billingRepository = billingRepository;
    }

    @Override
    public Billing createBill(Billing billing) {
    	System.out.println("Creating bill for patient " + billing.getPatientId());
        return billingRepository.save(billing);
    }

    @Override
    public Billing getBillById(Long id) {
        return billingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill not found"));
    }

    @Override
    public List<Billing> getBillsByPatient(Long patientId) {
        return billingRepository.findByPatientId(patientId);
    }

    @Override
    public List<Billing> getBillsByAppointment(Long appointmentId) {
        return billingRepository.findByAppointmentId(appointmentId);
    }

    @Override
    public List<Billing> getAllBills() {
        return billingRepository.findAll();
    }

    @Override
    public Billing updateBillStatus(Long id, String status) {
        Billing bill = getBillById(id);
        bill.setStatus(status);
        return billingRepository.save(bill);
    }

    @Override
    public void deleteBill(Long id) {
        billingRepository.deleteById(id);
    }
}