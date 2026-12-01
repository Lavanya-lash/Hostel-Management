package com.hostelmanagement.controller;

import com.hostelmanagement.dto.HostelStudentDTO;
import com.hostelmanagement.exception.BusinessException;
import com.hostelmanagement.service.HostelService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/hostel-students")
@CrossOrigin
public class HostelStudentController {

    private final HostelService service;

    public HostelStudentController(HostelService service) {
        this.service = service;
    }

    /* ---------- CRUD ---------- */

    @PostMapping
    public ResponseEntity<HostelStudentDTO> add(@Valid @RequestBody HostelStudentDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addStudent(dto));
    }

    // UPDATED: Now accepts page and size for pagination
    @GetMapping
    public org.springframework.data.domain.Page<HostelStudentDTO> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return service.getAllStudents(page, size);
    }

    @GetMapping("/{id}")
    public HostelStudentDTO getById(@PathVariable Integer id) {
        return service.getStudentById(id);
    }

    @PutMapping("/{id}")
    public HostelStudentDTO update(@PathVariable Integer id, @Valid @RequestBody HostelStudentDTO dto) {
        return service.updateStudent(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    /* ---------- REPORTS ---------- */

    @GetMapping("/reports/pending-fees")
    public List<HostelStudentDTO> reportPendingFees(
            @RequestParam(name = "amount") BigDecimal amount) {
        return service.getPendingFeesStudents(amount);
    }

    @GetMapping("/reports/room")
    public List<HostelStudentDTO> reportByRoom(@RequestParam(name = "roomNo") String roomNo) {
        return service.getStudentsByRoom(roomNo);
    }

    @GetMapping("/reports/admissions")
    public List<HostelStudentDTO> reportByAdmissionRange(
            @RequestParam(name = "start") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam(name = "end") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        
        if (start.isAfter(end)) {
            throw new BusinessException("Start date must be before or equal to End date");
        }
        return service.getStudentsByAdmissionRange(start, end);
    }
}