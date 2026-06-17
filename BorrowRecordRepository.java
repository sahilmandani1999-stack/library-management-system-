package com.library.repository;

import com.library.model.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    List<BorrowRecord> findByMemberId(Long memberId);
    List<BorrowRecord> findByBookId(Long bookId);
    List<BorrowRecord> findByStatus(BorrowRecord.BorrowStatus status);

    @Query("SELECT br FROM BorrowRecord br WHERE br.member.id = :memberId AND br.book.id = :bookId AND br.status = 'BORROWED'")
    Optional<BorrowRecord> findActiveBorrow(@Param("memberId") Long memberId, @Param("bookId") Long bookId);

    @Query("SELECT br FROM BorrowRecord br WHERE br.member.id = :memberId AND br.status = 'BORROWED'")
    List<BorrowRecord> findCurrentBorrowsByMember(@Param("memberId") Long memberId);

    @Query("SELECT br FROM BorrowRecord br WHERE br.status = 'BORROWED' AND br.dueDate < :today")
    List<BorrowRecord> findOverdueRecords(@Param("today") LocalDate today);

    @Query("SELECT COUNT(br) FROM BorrowRecord br WHERE br.member.id = :memberId AND br.status = 'BORROWED'")
    Long countActiveBorrowsByMember(@Param("memberId") Long memberId);

    @Query("SELECT br FROM BorrowRecord br WHERE br.member.id = :memberId ORDER BY br.borrowDate DESC")
    List<BorrowRecord> findBorrowHistoryByMember(@Param("memberId") Long memberId);
}
