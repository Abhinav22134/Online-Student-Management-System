package com.example.ssms.service;

import com.example.ssms.model.FeePayment;
import com.example.ssms.model.Student;
import com.example.ssms.repository.FeePaymentRepository;
import com.example.ssms.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class FeeService {

    private final FeePaymentRepository feeRepo;
    private final StudentRepository studentRepo;

    public FeeService(FeePaymentRepository feeRepo, StudentRepository studentRepo) {
        this.feeRepo = feeRepo;
        this.studentRepo = studentRepo;
    }

    @Transactional
    public FeePayment makePayment(Long studentId, Double amount) {
        Student student = studentRepo.findById(studentId).orElseThrow(() -> new RuntimeException("Student not found"));
        // decrease balance
        double newBalance = (student.getBalance() == null ? 0.0 : student.getBalance()) - amount;
        student.setBalance(newBalance);
        studentRepo.save(student);

        FeePayment payment = new FeePayment();
        payment.setStudentId(studentId);
        payment.setAmount(amount);
        payment.setDate(LocalDate.now());
        payment.setType("PAYMENT");
        return feeRepo.save(payment);
    }

    @Transactional
    public FeePayment makeRefund(Long studentId, Double amount) {
        Student student = studentRepo.findById(studentId).orElseThrow(() -> new RuntimeException("Student not found"));
        double newBalance = (student.getBalance() == null ? 0.0 : student.getBalance()) + amount;
        student.setBalance(newBalance);
        studentRepo.save(student);

        FeePayment refund = new FeePayment();
        refund.setStudentId(studentId);
        refund.setAmount(amount);
        refund.setDate(LocalDate.now());
        refund.setType("REFUND");
        return feeRepo.save(refund);
    }

    public List<FeePayment> getPaymentsForStudent(Long studentId) {
        return feeRepo.findByStudentId(studentId);
    }
}
