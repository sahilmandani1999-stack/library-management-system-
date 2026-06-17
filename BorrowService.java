package com.library.service;

import com.library.exception.LibraryException;
import com.library.exception.ResourceNotFoundException;
import com.library.model.Book;
import com.library.model.BorrowRecord;
import com.library.model.Member;
import com.library.repository.BookRepository;
import com.library.repository.BorrowRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class BorrowService {

    private final BorrowRecordRepository borrowRecordRepository;
    private final BookRepository bookRepository;
    private final MemberService memberService;
    private final BookService bookService;

    public BorrowService(BorrowRecordRepository borrowRecordRepository,
                         BookRepository bookRepository,
                         MemberService memberService,
                         BookService bookService) {
        this.borrowRecordRepository = borrowRecordRepository;
        this.bookRepository = bookRepository;
        this.memberService = memberService;
        this.bookService = bookService;
    }

    public BorrowRecord borrowBook(Long memberId, Long bookId, String notes) {
        Member member = memberService.validateMemberForBorrowing(memberId);

        Long currentBorrows = borrowRecordRepository.countActiveBorrowsByMember(memberId);
        int limit = memberService.getBorrowLimit(member.getMembershipType());
        if (currentBorrows >= limit) {
            throw new LibraryException("Borrow limit reached (" + limit + " books). Return a book first.");
        }

        borrowRecordRepository.findActiveBorrow(memberId, bookId).ifPresent(br -> {
            throw new LibraryException("Member already borrowed this book and hasn't returned it.");
        });

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book", "id", bookId));

        if (book.getAvailableCopies() <= 0) {
            throw new LibraryException("No available copies of '" + book.getTitle() + "'");
        }

        BorrowRecord record = new BorrowRecord();
        record.setMember(member);
        record.setBook(book);
        record.setBorrowDate(LocalDate.now());
        record.setDueDate(LocalDate.now().plusDays(14));
        record.setStatus(BorrowRecord.BorrowStatus.BORROWED);
        record.setFineAmount(0.0);
        record.setNotes(notes);

        BorrowRecord saved = borrowRecordRepository.save(record);
        bookService.decreaseAvailableCopies(bookId);
        return saved;
    }

    public BorrowRecord returnBook(Long borrowRecordId, String notes) {
        BorrowRecord record = borrowRecordRepository.findById(borrowRecordId)
                .orElseThrow(() -> new ResourceNotFoundException("BorrowRecord", "id", borrowRecordId));

        if (record.getStatus() == BorrowRecord.BorrowStatus.RETURNED) {
            throw new LibraryException("This book has already been returned.");
        }

        record.setReturnDate(LocalDate.now());
        record.setStatus(BorrowRecord.BorrowStatus.RETURNED);
        record.setFineAmount(record.calculateFine());
        if (notes != null) record.setNotes(notes);

        BorrowRecord updated = borrowRecordRepository.save(record);
        bookService.increaseAvailableCopies(record.getBook().getId());
        return updated;
    }

    @Transactional(readOnly = true)
    public List<BorrowRecord> getAllRecords() { return borrowRecordRepository.findAll(); }

    @Transactional(readOnly = true)
    public BorrowRecord getRecordById(Long id) {
        return borrowRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("BorrowRecord", "id", id));
    }

    @Transactional(readOnly = true)
    public List<BorrowRecord> getByMember(Long memberId) {
        return borrowRecordRepository.findBorrowHistoryByMember(memberId);
    }

    @Transactional(readOnly = true)
    public List<BorrowRecord> getCurrentByMember(Long memberId) {
        return borrowRecordRepository.findCurrentBorrowsByMember(memberId);
    }

    @Transactional(readOnly = true)
    public List<BorrowRecord> getByBook(Long bookId) {
        return borrowRecordRepository.findByBookId(bookId);
    }

    public List<BorrowRecord> getOverdueRecords() {
        List<BorrowRecord> overdue = borrowRecordRepository.findOverdueRecords(LocalDate.now());
        overdue.forEach(r -> {
            r.setStatus(BorrowRecord.BorrowStatus.OVERDUE);
            r.setFineAmount(r.calculateFine());
        });
        return borrowRecordRepository.saveAll(overdue);
    }
}
