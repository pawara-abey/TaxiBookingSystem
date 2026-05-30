package com.taxibookingsystem.service;

import com.taxibookingsystem.model.Payment;
import com.taxibookingsystem.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public void createPayment(Payment payment) {
        paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(String paymentId) {
        return paymentRepository.findById(paymentId).orElse(null);
    }

    public void updatePayment(String paymentId, String method, String status) {
        Payment payment = getPaymentById(paymentId);
        if (payment != null) {
            payment.setMethod(method);
            payment.setStatus(status);
            paymentRepository.save(payment);
        }
    }

    public void deletePayment(String paymentId) {
        paymentRepository.deleteById(paymentId);
    }
}
