package com.example.orchestration.entities;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="loan_applications")
@Data@NoArgsConstructor
@AllArgsConstructor
public class LoanApp {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="loan_app_id",nullable = false,unique = true)
    private String loanAppId;
    @Column(name="borrower_id")
    private String borrowerId;
    @Column(name="requested_amount")
    private Double requestedAmount;
    @Enumerated(EnumType.STRING)
    @Column(name="status")
    private LoanStatus status;


}
