package com.library.management.controller;

import com.library.management.model.Book;
import com.library.management.model.IssueBook;
import com.library.management.model.Librarian;
import com.library.management.service.LibraryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final LibraryService libraryService;

    public ApiController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping("/books")
    public List<Book> listBooks() {
        return libraryService.getAllBooks();
    }

    @PostMapping("/books")
    public ResponseEntity<Book> createBook(@Valid @RequestBody Book book) {
        return ResponseEntity.status(HttpStatus.CREATED).body(libraryService.addBook(book));
    }

    @DeleteMapping("/books/{id}")
    public ResponseEntity<Void> removeBook(@PathVariable Long id) {
        libraryService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/issues")
    public List<IssueBook> listIssues() {
        return libraryService.getAllIssues();
    }

    @PostMapping("/issues")
    public ResponseEntity<?> issueBook(@RequestBody Map<String, Object> payload) {
        try {
            String callno = String.valueOf(payload.get("bookCallno"));
            Integer studentId = Integer.valueOf(String.valueOf(payload.get("studentId")));
            String studentName = String.valueOf(payload.get("studentName"));
            String studentContact = String.valueOf(payload.get("studentContact"));
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(libraryService.issueBook(callno, studentId, studentName, studentContact));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/issues/return")
    public ResponseEntity<?> returnBook(@RequestBody Map<String, Object> payload) {
        try {
            String callno = String.valueOf(payload.get("bookCallno"));
            Integer studentId = Integer.valueOf(String.valueOf(payload.get("studentId")));
            libraryService.returnBook(callno, studentId);
            return ResponseEntity.ok(Map.of("status", "returned"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/librarians")
    public List<Librarian> listLibrarians() {
        return libraryService.getAllLibrarians();
    }

    @PostMapping("/librarians")
    public ResponseEntity<Librarian> createLibrarian(@Valid @RequestBody Librarian librarian) {
        return ResponseEntity.status(HttpStatus.CREATED).body(libraryService.addLibrarian(librarian));
    }
}
