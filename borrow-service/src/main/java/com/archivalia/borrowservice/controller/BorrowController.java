package com.archivalia.borrowservice.controller;

import com.archivalia.borrowservice.entity.Borrow;
import com.archivalia.borrowservice.repository.BorrowRepository;
import com.archivalia.borrowservice.feign.BookClient;
import com.archivalia.borrowservice.dto.Book;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/borrows")
public class BorrowController {

    private final BorrowRepository repository;
    private final BookClient bookClient;

    public BorrowController(BorrowRepository repository,BookClient bookClient) {
        this.repository = repository;
        this.bookClient=bookClient;
    }
    
    @GetMapping("/book/{bookId}")
    public Object getBookFromBookService(@PathVariable Long bookId) {
        return bookClient.getBook(bookId);
    }

    // Get all borrow records
    @GetMapping
    public List<Borrow> getAllBorrows() {
        return repository.findAll();
    }

    // Get borrow record by ID
    @GetMapping("/{id}")
    public Borrow getBorrow(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // Create a borrow record
    @PostMapping
    public Borrow createBorrow(@RequestBody Borrow borrow) {
        return repository.save(borrow);
    }
    @DeleteMapping("/{id}")
    public String deleteBorrow(@PathVariable Long id) {
        repository.deleteById(id);
        return "Borrow record deleted successfully";
    }

    // Update a borrow record
    @PutMapping("/{id}")
    public Borrow updateBorrow(@PathVariable Long id,
                               @RequestBody Borrow borrow) {
        borrow.setBorrowId(id);
        return repository.save(borrow);
    }
    
    @PostMapping("/borrow")
    public Object borrowBook(@RequestBody Borrow borrow) {

        Book book = bookClient.getBook(borrow.getBookId());

        if (book == null) {
            return "Book not found";
        }

        if (book.getAvailableCopies() <= 0) {
            return "Book is not available";
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        bookClient.updateBook(book.getBookId(), book);

        return repository.save(borrow);
    }
    
    @PutMapping("/return/{borrowId}")
    public Object returnBook(@PathVariable Long borrowId) {

        Borrow borrow = repository.findById(borrowId).orElse(null);

        if (borrow == null) {
            return "Borrow record not found";
        }

        borrow.setReturnDate(java.time.LocalDate.now());

        Book book = bookClient.getBook(borrow.getBookId());

        if (book != null) {
            book.setAvailableCopies(book.getAvailableCopies() + 1);
            bookClient.updateBook(book.getBookId(), book);
        }

        return repository.save(borrow);
    }
    
}