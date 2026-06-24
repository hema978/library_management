package com.cognizant.librarymanagement.fine;

import org.springframework.stereotype.Service;

@Service
public class FineService {

    private final FineRecordRepository fineRepository;

    public FineService(FineRecordRepository fineRepository) {
        this.fineRepository = fineRepository;
    }

    public FineRecord calculateFine(FineRecord fineRecord) {

        double amount = fineRecord.getOverdueDays() * 5.0;

        fineRecord.setFineAmount(amount);
        fineRecord.setPaymentStatus(PaymentStatus.PENDING);

        return fineRepository.save(fineRecord);
    }

    public FineRecord payFine(Integer fineId) {

        FineRecord fineRecord = fineRepository.findById(fineId)
                .orElseThrow(() -> new RuntimeException("Fine Record Not Found"));

        fineRecord.setPaymentStatus(PaymentStatus.PAID);

        return fineRepository.save(fineRecord);
    }

    public FineRecord getFineDetails(Integer fineId) {
        return fineRepository.findById(fineId)
                .orElseThrow(() -> new RuntimeException("Fine Record Not Found"));
    }
}
