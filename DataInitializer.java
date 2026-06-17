package com.library.config;

import com.library.model.Book;
import com.library.model.Member;
import com.library.repository.BookRepository;
import com.library.repository.MemberRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    public DataInitializer(BookRepository bookRepository, MemberRepository memberRepository) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
    }

    @Override
    public void run(String... args) {
        if (bookRepository.count() == 0) {
            loadBooks();
            loadMembers();
            System.out.println("✅ Sample data loaded!");
        }
    }

    private void loadBooks() {
        Book b1 = new Book();
        b1.setTitle("Clean Code");
        b1.setAuthor("Robert C. Martin");
        b1.setIsbn("978-0132350884");
        b1.setCategory("Programming");
        b1.setPublisher("Prentice Hall");
        b1.setPublishedYear(2008);
        b1.setTotalCopies(5);
        b1.setAvailableCopies(5);
        b1.setStatus(Book.BookStatus.AVAILABLE);

        Book b2 = new Book();
        b2.setTitle("Effective Java");
        b2.setAuthor("Joshua Bloch");
        b2.setIsbn("978-0134685991");
        b2.setCategory("Programming");
        b2.setPublisher("Addison-Wesley");
        b2.setPublishedYear(2018);
        b2.setTotalCopies(3);
        b2.setAvailableCopies(3);
        b2.setStatus(Book.BookStatus.AVAILABLE);

        Book b3 = new Book();
        b3.setTitle("Spring Boot in Action");
        b3.setAuthor("Craig Walls");
        b3.setIsbn("978-1617292545");
        b3.setCategory("Programming");
        b3.setPublisher("Manning");
        b3.setPublishedYear(2015);
        b3.setTotalCopies(4);
        b3.setAvailableCopies(4);
        b3.setStatus(Book.BookStatus.AVAILABLE);

        Book b4 = new Book();
        b4.setTitle("Introduction to Algorithms");
        b4.setAuthor("Cormen et al.");
        b4.setIsbn("978-0262046305");
        b4.setCategory("Computer Science");
        b4.setPublisher("MIT Press");
        b4.setPublishedYear(2022);
        b4.setTotalCopies(6);
        b4.setAvailableCopies(6);
        b4.setStatus(Book.BookStatus.AVAILABLE);

        bookRepository.saveAll(List.of(b1, b2, b3, b4));
    }

    private void loadMembers() {
        Member m1 = new Member();
        m1.setFirstName("Sahil");
        m1.setLastName("Patel");
        m1.setEmail("sahil.patel@student.edu");
        m1.setPhone("9876543210");
        m1.setAddress("Braunschweig, Germany");
        m1.setDateOfBirth(LocalDate.of(2000, 5, 15));
        m1.setMembershipType(Member.MembershipType.STUDENT);
        m1.setMembershipExpiry(LocalDate.now().plusYears(1));
        m1.setStatus(Member.MemberStatus.ACTIVE);

        Member m2 = new Member();
        m2.setFirstName("Max");
        m2.setLastName("Mustermann");
        m2.setEmail("max@library.com");
        m2.setPhone("9876543211");
        m2.setAddress("Berlin, Germany");
        m2.setDateOfBirth(LocalDate.of(1990, 3, 20));
        m2.setMembershipType(Member.MembershipType.PREMIUM);
        m2.setMembershipExpiry(LocalDate.now().plusYears(1));
        m2.setStatus(Member.MemberStatus.ACTIVE);

        memberRepository.saveAll(List.of(m1, m2));
    }
}
