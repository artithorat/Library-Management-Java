package com.library.management.model;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "issuebooks")
public class IssueBook {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "bookcallno", nullable = false, length = 50)
    private String bookCallno;

    @NotNull
    @Column(name = "studentid", nullable = false)
    private Integer studentId;

    @NotBlank
    @Column(name = "studentname", nullable = false, length = 50)
    private String studentName;

    @NotBlank
    @Column(name = "studentcontact", nullable = false, length = 20)
    private String studentContact;

    @Column(name = "issueddate", nullable = false)
    private LocalDateTime issuedDate = LocalDateTime.now();

    @Column(nullable = false)
    private boolean returned = false;

    public IssueBook() {}

    public IssueBook(String bookCallno, Integer studentId, String studentName, String studentContact) {
        this.bookCallno = bookCallno;
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentContact = studentContact;
        this.issuedDate = LocalDateTime.now();
        this.returned = false;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getBookCallno() { return bookCallno; }
    public void setBookCallno(String bookCallno) { this.bookCallno = bookCallno; }
    public Integer getStudentId() { return studentId; }
    public void setStudentId(Integer studentId) { this.studentId = studentId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getStudentContact() { return studentContact; }
    public void setStudentContact(String studentContact) { this.studentContact = studentContact; }
    public LocalDateTime getIssuedDate() { return issuedDate; }
    public void setIssuedDate(LocalDateTime issuedDate) { this.issuedDate = issuedDate; }
    public boolean isReturned() { return returned; }
    public void setReturned(boolean returned) { this.returned = returned; }
}
