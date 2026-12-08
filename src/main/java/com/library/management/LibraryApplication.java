package com.library.management;

import com.library.management.model.Book;
import com.library.management.model.IssueBook;
import com.library.management.model.Librarian;
import com.library.management.repository.BookRepository;
import com.library.management.repository.IssueBookRepository;
import com.library.management.repository.LibrarianRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LibraryApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibraryApplication.class, args);
    }

    @Bean
    CommandLineRunner seedData(
            BookRepository bookRepo,
            LibrarianRepository librarianRepo,
            IssueBookRepository issueRepo) {
        return args -> {
            if (bookRepo.count() == 0) {
                bookRepo.save(new Book("A@4", "C In Depth", "Shrivastav", "BPB", 2, 2));
                bookRepo.save(new Book("B@1", "DBMS", "Korth", "Pearson", 3, 0));
                bookRepo.save(new Book("G@12", "Let's See", "Yashwant Kanetkar", "BPB", 10, 0));
            }
            if (librarianRepo.count() == 0) {
                librarianRepo.save(new Librarian("Prabhakar", "ppp", "prabhakar@gmail.com", "Sector 10", "Noida", "9998328238"));
                librarianRepo.save(new Librarian("Sumedh", "sumesh", "sumesh@gmail.com", "MG Road", "Pune", "9382393282"));
            }
            if (issueRepo.count() == 0) {
                issueRepo.save(new IssueBook("A@4", 23, "Karan", "932992932"));
                issueRepo.save(new IssueBook("A@4", 335, "Sumedh", "9567656575"));
            }
        };
    }
}
