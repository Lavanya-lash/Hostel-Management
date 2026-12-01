package com.hostelmanagement.repository;

import com.hostelmanagement.model.HostelStudent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface HostelRepository extends JpaRepository<HostelStudent, Integer> {

    // EXPLICIT QUERY: This strictly compares the exact database column 'PendingFees' to the 'amount'
    @Query("SELECT h FROM HostelStudent h WHERE h.pendingFees > :amount")
    List<HostelStudent> findByPendingFeesGreaterThan(@Param("amount") BigDecimal amount);
    
    List<HostelStudent> findByRoomNumber(String roomNumber);
    
    List<HostelStudent> findByAdmissionDateBetween(LocalDate start, LocalDate end);
}