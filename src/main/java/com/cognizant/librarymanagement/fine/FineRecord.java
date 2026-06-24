package com.cognizant.librarymanagement.fine;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "fine_record")
public class FineRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer fineId;

    private Integer memberId;

    private Integer bookId;

    private Integer overdueDays;

    private Double fineAmount;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    public FineRecord() {
    }

    public FineRecord(Integer fineId, Integer memberId, Integer bookId,
                      Integer overdueDays, Double fineAmount, PaymentStatus paymentStatus) {
        this.fineId = fineId;
        this.memberId = memberId;
        this.bookId = bookId;
        this.overdueDays = overdueDays;
        this.fineAmount = fineAmount;
        this.paymentStatus = paymentStatus;
    }

    public Integer getFineId() {
        return fineId;
    }

    public void setFineId(Integer fineId) {
        this.fineId = fineId;
    }

    public Integer getMemberId() {
        return memberId;
    }

    public void setMemberId(Integer memberId) {
        this.memberId = memberId;
    }

    public Integer getBookId() {
        return bookId;
    }

    public void setBookId(Integer bookId) {
        this.bookId = bookId;
    }

    public Integer getOverdueDays() {
        return overdueDays;
    }

    public void setOverdueDays(Integer overdueDays) {
        this.overdueDays = overdueDays;
    }

    public Double getFineAmount() {
        return fineAmount;
    }

    public void setFineAmount(Double fineAmount) {
        this.fineAmount = fineAmount;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}
