package com.library.management.repository;

import com.library.management.model.IssueBook;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IssueBookRepository extends JpaRepository<IssueBook, Long> {
    Optional<IssueBook> findFirstByBookCallnoAndStudentIdAndReturnedFalse(String bookCallno, Integer studentId);
}
