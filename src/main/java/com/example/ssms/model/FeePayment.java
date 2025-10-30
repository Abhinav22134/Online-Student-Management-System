package com.example.ssms.model;

import javax.persistence.*;
import java.time.LocalDate;
import lombok.*;

@Entity
@Table(name = "fee_payments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeePayment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long studentId;
    private Double amount;
    private LocalDate date;
    private String type; // PAYMENT or REFUND
}
