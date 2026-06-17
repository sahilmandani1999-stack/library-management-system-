package com.library.controller;

import com.library.model.BorrowRecord;
import com.library.repository.BookRepository;
import com.library.repository.BorrowRecordRepository;
import com.library.repository.MemberRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BorrowRecordRepository borrowRecordRepository;

    public DashboardController(BookRepository bookRepository,
                                MemberRepository memberRepository,
                                BorrowRecordRepository borrowRecordRepository) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.borrowRecordRepository = borrowRecordRepository;
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalBooks", bookRepository.count());
        stats.put("availableBooks", bookRepository.findAvailableBooks().size());
        stats.put("totalMembers", memberRepository.count());
        stats.put("activeMembers", memberRepository.countActiveMembers());
        stats.put("totalBorrows", borrowRecordRepository.count());
        stats.put("currentlyBorrowed", borrowRecordRepository.findByStatus(BorrowRecord.BorrowStatus.BORROWED).size());
        stats.put("overdueBooks", borrowRecordRepository.findOverdueRecords(LocalDate.now()).size());
        stats.put("date", LocalDate.now().toString());
        return ResponseEntity.ok(stats);
    }
}
