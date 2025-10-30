package com.example.ssms.controller;

import com.example.ssms.model.FeePayment;
import com.example.ssms.service.FeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/fees")
public class FeeController {

    private final FeeService feeService;

    public FeeController(FeeService feeService) {
        this.feeService = feeService;
    }

    @PostMapping("/pay")
    public ResponseEntity<FeePayment> pay(@RequestBody Map<String, Object> body) {
        Long studentId = Long.valueOf(body.get("studentId").toString());
        Double amount = Double.valueOf(body.get("amount").toString());
        return ResponseEntity.ok(feeService.makePayment(studentId, amount));
    }

    @PostMapping("/refund")
    public ResponseEntity<FeePayment> refund(@RequestBody Map<String, Object> body) {
        Long studentId = Long.valueOf(body.get("studentId").toString());
        Double amount = Double.valueOf(body.get("amount").toString());
        return ResponseEntity.ok(feeService.makeRefund(studentId, amount));
    }

    @GetMapping("/student/{id}")
    public ResponseEntity<List<FeePayment>> payments(@PathVariable Long id) {
        return ResponseEntity.ok(feeService.getPaymentsForStudent(id));
    }
}
