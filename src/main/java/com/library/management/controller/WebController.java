package com.library.management.controller;

import com.library.management.model.Book;
import com.library.management.model.Librarian;
import com.library.management.service.LibraryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class WebController {

    private final LibraryService libraryService;

    public WebController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("books", libraryService.getAllBooks());
        model.addAttribute("issues", libraryService.getAllIssues());
        model.addAttribute("librarians", libraryService.getAllLibrarians());
        return "index";
    }

    @PostMapping("/books/add")
    public String addBook(@ModelAttribute Book book, RedirectAttributes redirectAttributes) {
        try {
            libraryService.addBook(book);
            redirectAttributes.addFlashAttribute("message", "Book added successfully.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Could not add book: " + e.getMessage());
        }
        return "redirect:/";
    }

    @PostMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        libraryService.deleteBook(id);
        redirectAttributes.addFlashAttribute("message", "Book deleted.");
        return "redirect:/";
    }

    @PostMapping("/issues/issue")
    public String issueBook(
            @RequestParam String bookCallno,
            @RequestParam Integer studentId,
            @RequestParam String studentName,
            @RequestParam String studentContact,
            RedirectAttributes redirectAttributes) {
        try {
            libraryService.issueBook(bookCallno, studentId, studentName, studentContact);
            redirectAttributes.addFlashAttribute("message", "Book issued to " + studentName + ".");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/";
    }

    @PostMapping("/issues/return")
    public String returnBook(
            @RequestParam String bookCallno,
            @RequestParam Integer studentId,
            RedirectAttributes redirectAttributes) {
        try {
            libraryService.returnBook(bookCallno, studentId);
            redirectAttributes.addFlashAttribute("message", "Book returned successfully.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/";
    }

    @PostMapping("/librarians/add")
    public String addLibrarian(@ModelAttribute Librarian librarian, RedirectAttributes redirectAttributes) {
        try {
            libraryService.addLibrarian(librarian);
            redirectAttributes.addFlashAttribute("message", "Librarian added successfully.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Could not add librarian: " + e.getMessage());
        }
        return "redirect:/";
    }

    @PostMapping("/librarians/delete/{id}")
    public String deleteLibrarian(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        libraryService.deleteLibrarian(id);
        redirectAttributes.addFlashAttribute("message", "Librarian removed.");
        return "redirect:/";
    }
}
