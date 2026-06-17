package com.library.controller;

import com.library.model.BorrowRecord;
import com.library.service.BorrowService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/borrows")
@CrossOrigin(origins = "*")
public class BorrowController {

    private final BorrowService borrowService;

    public BorrowController(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    @PostMapping
    public ResponseEntity<BorrowRecord> borrowBook(@RequestBody Map<String, Object> request) {
        Long memberId = Long.valueOf(request.get("memberId").toString());
        Long bookId = Long.valueOf(request.get("bookId").toString());
        String notes = request.containsKey("notes") ? request.get("notes").toString() : null;
        return new ResponseEntity<>(borrowService.borrowBook(memberId, bookId, notes), HttpStatus.CREATED);
    }

    @PutMapping("/return")
    public ResponseEntity<BorrowRecord> returnBook(@RequestBody Map<String, Object> request) {
        Long recordId = Long.valueOf(request.get("borrowRecordId").toString());
        String notes = request.containsKey("notes") ? request.get("notes").toString() : null;
        return ResponseEntity.ok(borrowService.returnBook(recordId, notes));
    }

    @GetMapping
    public ResponseEntity<List<BorrowRecord>> getAllRecords() {
        return ResponseEntity.ok(borrowService.getAllRecords());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BorrowRecord> getRecordById(@PathVariable Long id) {
        return ResponseEntity.ok(borrowService.getRecordById(id));
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<BorrowRecord>> getByMember(@PathVariable Long memberId) {
        return ResponseEntity.ok(borrowService.getByMember(memberId));
    }

    @GetMapping("/member/{memberId}/current")
    public ResponseEntity<List<BorrowRecord>> getCurrentByMember(@PathVariable Long memberId) {
        return ResponseEntity.ok(borrowService.getCurrentByMember(memberId));
    }

    @GetMapping("/book/{bookId}")
    public ResponseEntity<List<BorrowRecord>> getByBook(@PathVariable Long bookId) {
        return ResponseEntity.ok(borrowService.getByBook(bookId));
    }

    @GetMapping("/overdue")
    public ResponseEntity<List<BorrowRecord>> getOverdue() {
        return ResponseEntity.ok(borrowService.getOverdueRecords());
    }
}
