package com.cognizant.librarymanagement.circulation;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cognizant.librarymanagement.book.Book;
import com.cognizant.librarymanagement.book.BookRepository;

@Service
public class CirculationService {

    private final BorrowRecordRepository borrowRepository;
    private final BookRepository bookRepository;

    public CirculationService(BorrowRecordRepository borrowRepository, BookRepository bookRepository) {
        this.borrowRepository = borrowRepository;
        this.bookRepository = bookRepository;
    }

    public BorrowRecord borrowBook(BorrowRecord record) {

        Book book = bookRepository.findById(record.getBookId())
                .orElseThrow(() -> new RuntimeException("Book Not Found"));

        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("No copies available");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        record.setBorrowDate(LocalDate.now());
        record.setDueDate(LocalDate.now().plusDays(15));

        return borrowRepository.save(record);
    }

    public BorrowRecord returnBook(Integer borrowId) {

        BorrowRecord record = borrowRepository.findById(borrowId)
                .orElseThrow(() -> new RuntimeException("Borrow Record Not Found"));

        Book book = bookRepository.findById(record.getBookId())
                .orElseThrow(() -> new RuntimeException("Book Not Found"));

        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        record.setReturnDate(LocalDate.now());

        return borrowRepository.save(record);
    }

    public List<BorrowRecord> getBorrowHistory(Integer memberId) {
        return borrowRepository.findByMemberId(memberId);
    }
}
