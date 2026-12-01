package com.hostelmanagement.service;

import com.hostelmanagement.dto.HostelStudentDTO;
import com.hostelmanagement.exception.BusinessException;
import com.hostelmanagement.exception.NotFoundException;
import com.hostelmanagement.model.HostelStudent;
import com.hostelmanagement.repository.HostelRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HostelServiceImpl implements HostelService {

    private final HostelRepository repo;

    public HostelServiceImpl(HostelRepository repo) {
        this.repo = repo;
    }

    @Override
    @Transactional
    public HostelStudentDTO addStudent(HostelStudentDTO dto) {
        validate(dto);
        HostelStudent entity = toEntity(dto);
        // Auto-calculation: PendingFees = TotalFees - FeesPaid
        entity.setPendingFees(dto.getTotalFees().subtract(dto.getFeesPaid()));
        return toDTO(repo.save(entity), dto.getTotalFees());
    }

    // THIS IS THE NEW PAGINATED METHOD
    @Override
    public Page<HostelStudentDTO> getAllStudents(int page, int size) {
        // Create a Pageable object with page number, size, and sort by ID descending
        Pageable pageable = PageRequest.of(page, size, Sort.by("studentId").descending());
        
        // Find all using pagination, then map each entity to DTO
        return repo.findAll(pageable).map(e -> toDTO(e, e.getPendingFees().add(e.getFeesPaid())));
    }

    @Override
    public HostelStudentDTO getStudentById(Integer id) {
        HostelStudent e = findOrThrow(id);
        return toDTO(e, e.getPendingFees().add(e.getFeesPaid()));
    }

    @Override
    @Transactional
    public HostelStudentDTO updateStudent(Integer id, HostelStudentDTO dto) {
        HostelStudent existing = findOrThrow(id);
        validate(dto);

        existing.setStudentName(dto.getStudentName());
        existing.setRoomNumber(dto.getRoomNumber());
        existing.setAdmissionDate(dto.getAdmissionDate());
        existing.setFeesPaid(dto.getFeesPaid());
        existing.setPendingFees(dto.getTotalFees().subtract(dto.getFeesPaid()));

        HostelStudent saved = repo.save(existing);
        return toDTO(saved, dto.getTotalFees());
    }

    @Override
    @Transactional
    public void deleteStudent(Integer id) {
        if (!repo.existsById(id)) throw new NotFoundException("Student not found with ID " + id);
        repo.deleteById(id);
    }

    @Override
    public List<HostelStudentDTO> getPendingFeesStudents(BigDecimal amount) {
        return repo.findByPendingFeesGreaterThan(amount).stream()
                .map(e -> toDTO(e, e.getPendingFees().add(e.getFeesPaid())))
                .collect(Collectors.toList());
    }

    @Override
    public List<HostelStudentDTO> getStudentsByRoom(String roomNo) {
        if (roomNo == null || roomNo.isBlank())
            throw new BusinessException("Room number is required");
        return repo.findByRoomNumber(roomNo).stream()
                .map(e -> toDTO(e, e.getPendingFees().add(e.getFeesPaid())))
                .collect(Collectors.toList());
    }

    @Override
    public List<HostelStudentDTO> getStudentsByAdmissionRange(LocalDate start, LocalDate end) {
        if (start == null || end == null)
            throw new BusinessException("Both start and end dates are required");
        if (start.isAfter(end))
            throw new BusinessException("Start date must be before end date");
        return repo.findByAdmissionDateBetween(start, end).stream()
                .map(e -> toDTO(e, e.getPendingFees().add(e.getFeesPaid())))
                .collect(Collectors.toList());
    }

    // ---------- HELPER METHODS ----------

    private HostelStudent findOrThrow(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found with ID " + id));
    }

    private void validate(HostelStudentDTO dto) {
        if (dto.getFeesPaid() == null || dto.getTotalFees() == null)
            throw new BusinessException("Fees fields are required");
        if (dto.getFeesPaid().compareTo(BigDecimal.ZERO) < 0)
            throw new BusinessException("Fees paid cannot be negative");
        if (dto.getTotalFees().compareTo(BigDecimal.ZERO) < 0)
            throw new BusinessException("Total fees cannot be negative");
        if (dto.getFeesPaid().compareTo(dto.getTotalFees()) > 0)
            throw new BusinessException("Fees paid cannot exceed total fees");
    }

    private HostelStudent toEntity(HostelStudentDTO dto) {
        HostelStudent e = new HostelStudent();
        e.setStudentName(dto.getStudentName());
        e.setRoomNumber(dto.getRoomNumber());
        e.setAdmissionDate(dto.getAdmissionDate());
        e.setFeesPaid(dto.getFeesPaid());
        return e;
    }

    private HostelStudentDTO toDTO(HostelStudent e, BigDecimal totalFees) {
        return new HostelStudentDTO(
                e.getStudentId(), e.getStudentName(), e.getRoomNumber(),
                e.getAdmissionDate(), e.getFeesPaid(),
                e.getPendingFees(), totalFees);
    }
}