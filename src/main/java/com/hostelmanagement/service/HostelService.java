package com.hostelmanagement.service;

import com.hostelmanagement.dto.HostelStudentDTO;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface HostelService {

    HostelStudentDTO addStudent(HostelStudentDTO dto);

    // THIS is the method that returns the Page object for pagination
    Page<HostelStudentDTO> getAllStudents(int page, int size);

    HostelStudentDTO getStudentById(Integer id);

    HostelStudentDTO updateStudent(Integer id, HostelStudentDTO dto);

    void deleteStudent(Integer id);

    List<HostelStudentDTO> getPendingFeesStudents(BigDecimal amount);

    List<HostelStudentDTO> getStudentsByRoom(String roomNo);

    List<HostelStudentDTO> getStudentsByAdmissionRange(LocalDate start, LocalDate end);
}