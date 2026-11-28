package com.archivalia.bookservice.controller;

import com.archivalia.bookservice.entity.Book;
import com.archivalia.bookservice.repository.BookRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookRepository repository;

    public BookController(BookRepository repository) {
        this.repository = repository;
    }

    // Get all books
    @GetMapping
    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    // Get book by ID
    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // Search books by title
    @GetMapping("/search")
    public List<Book> searchBooks(@RequestParam String title) {
        return repository.findByTitleContainingIgnoreCase(title);
    }

    // Add a new book
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return repository.save(book);
    }

    // Update a book
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book book) {
        book.setBookId(id);
        return repository.save(book);
    }

    // Delete a book
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        repository.deleteById(id);
        return "Book deleted successfully";
    }
}