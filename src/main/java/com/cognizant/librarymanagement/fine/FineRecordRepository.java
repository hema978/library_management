package com.cognizant.librarymanagement.fine;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FineRecordRepository extends JpaRepository<FineRecord, Integer> {

    List<FineRecord> findByMemberId(Integer memberId);
}
