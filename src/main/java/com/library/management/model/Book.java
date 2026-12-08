package com.library.management.model;

import javax.persistence.*;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Call number is required")
    @Column(nullable = false, unique = true, length = 100)
    private String callno;

    @NotBlank(message = "Book name is required")
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Author is required")
    @Column(nullable = false, length = 100)
    private String author;

    @NotBlank(message = "Publisher is required")
    @Column(nullable = false, length = 100)
    private String publisher;

    @Min(0)
    @Column(nullable = false)
    private int quantity;

    @Min(0)
    @Column(nullable = false)
    private int issued = 0;

    @Column(name = "added_date", nullable = false)
    private LocalDateTime addedDate = LocalDateTime.now();

    public Book() {}

    public Book(String callno, String name, String author, String publisher, int quantity, int issued) {
        this.callno = callno;
        this.name = name;
        this.author = author;
        this.publisher = publisher;
        this.quantity = quantity;
        this.issued = issued;
        this.addedDate = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCallno() { return callno; }
    public void setCallno(String callno) { this.callno = callno; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public int getIssued() { return issued; }
    public void setIssued(int issued) { this.issued = issued; }
    public LocalDateTime getAddedDate() { return addedDate; }
    public void setAddedDate(LocalDateTime addedDate) { this.addedDate = addedDate; }
}
