package com.library.management.service;

import com.library.management.model.Book;
import com.library.management.model.IssueBook;
import com.library.management.model.Librarian;
import com.library.management.repository.BookRepository;
import com.library.management.repository.IssueBookRepository;
import com.library.management.repository.LibrarianRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LibraryService {

    private final BookRepository bookRepository;
    private final LibrarianRepository librarianRepository;
    private final IssueBookRepository issueBookRepository;

    public LibraryService(
            BookRepository bookRepository,
            LibrarianRepository librarianRepository,
            IssueBookRepository issueBookRepository) {
        this.bookRepository = bookRepository;
        this.librarianRepository = librarianRepository;
        this.issueBookRepository = issueBookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    public List<Librarian> getAllLibrarians() {
        return librarianRepository.findAll();
    }

    public Librarian addLibrarian(Librarian librarian) {
        return librarianRepository.save(librarian);
    }

    public void deleteLibrarian(Long id) {
        librarianRepository.deleteById(id);
    }

    public List<IssueBook> getAllIssues() {
        return issueBookRepository.findAll();
    }

    @Transactional
    public IssueBook issueBook(String callno, Integer studentId, String studentName, String studentContact) {
        Book book = bookRepository.findByCallno(callno)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with callno: " + callno));
        if (book.getQuantity() <= 0) {
            throw new IllegalStateException("No available copies for book: " + callno);
        }
        book.setQuantity(book.getQuantity() - 1);
        book.setIssued(book.getIssued() + 1);
        bookRepository.save(book);

        IssueBook issue = new IssueBook(callno, studentId, studentName, studentContact);
        return issueBookRepository.save(issue);
    }

    @Transactional
    public void returnBook(String callno, Integer studentId) {
        IssueBook issue = issueBookRepository
                .findFirstByBookCallnoAndStudentIdAndReturnedFalse(callno, studentId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No active issue found for callno " + callno + " and student ID " + studentId));
        issue.setReturned(true);
        issueBookRepository.save(issue);

        bookRepository.findByCallno(callno).ifPresent(book -> {
            book.setQuantity(book.getQuantity() + 1);
            if (book.getIssued() > 0) {
                book.setIssued(book.getIssued() - 1);
            }
            bookRepository.save(book);
        });
    }
}
