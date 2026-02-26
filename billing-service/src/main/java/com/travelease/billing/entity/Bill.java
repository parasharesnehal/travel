package com.travelease.billing.entity;
import jakarta.persistence.*;import lombok.*;import java.time.LocalDateTime;
@Entity @Table(name="bills") @Data @NoArgsConstructor @AllArgsConstructor @Builder public class Bill { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="bill_id") private Long billId; @Column(name="stay_id") private Long stayId; private Double amount; @Column(name="generated_date") private LocalDateTime generatedDate; private String status; @PrePersist void p(){ if(generatedDate==null) generatedDate=LocalDateTime.now(); if(status==null) status="Open"; } }
