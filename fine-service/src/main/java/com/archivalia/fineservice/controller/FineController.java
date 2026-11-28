package com.archivalia.fineservice.controller;

import com.archivalia.fineservice.entity.Fine;
import com.archivalia.fineservice.repository.FineRepository;
import org.springframework.web.bind.annotation.*;
import com.archivalia.fineservice.feign.BorrowClient;
import java.util.List;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
@RestController
@RequestMapping("/fines")
public class FineController {

    private final FineRepository repository;
    private final BorrowClient borrowClient;
    
    public FineController(FineRepository repository,BorrowClient borrowClient) {
        this.repository = repository;
        this.borrowClient=borrowClient;
    }

    @GetMapping
    public List<Fine> getAllFines() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Fine getFine(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }
    
    @DeleteMapping("/{id}")
    public String deleteFine(@PathVariable Long id) {
        repository.deleteById(id);
        return "Fine record deleted successfully";
    }
    
    @PutMapping("/{id}")
    public Fine updateFine(@PathVariable Long id,
                           @RequestBody Fine fine) {
        fine.setFineId(id);
        return repository.save(fine);
    }

    @PostMapping
    public Fine createFine(@RequestBody Fine fine) {
        return repository.save(fine);
    }
    
    @PostMapping("/calculate")
    public Fine calculateFine(@RequestBody Fine fine) {

        long days = ChronoUnit.DAYS.between(
                fine.getDueDate(),
                fine.getReturnDate()
        );

        if (days < 0) {
            days = 0;
        }

        fine.setLateDays((int) days);
        fine.setFineAmount(days * 10);

        return repository.save(fine);
    }
    
    @GetMapping("/borrow/{borrowId}")
    public Object getBorrowFromBorrowService(@PathVariable Long borrowId) {
        return borrowClient.getBorrow(borrowId);
    }
    
    @PostMapping("/calculate/{borrowId}")
    public Object calculateFineFromBorrow(@PathVariable Long borrowId) {

        com.archivalia.fineservice.dto.Borrow borrow =
                borrowClient.getBorrow(borrowId);

        if (borrow == null) {
            return "Borrow record not found";
        }

        if (borrow.getReturnDate() == null) {
            return "Book has not been returned yet";
        }

        long days = ChronoUnit.DAYS.between(
                borrow.getDueDate(),
                borrow.getReturnDate()
        );

        if (days < 0) {
            days = 0;
        }

        Fine fine = new Fine();

        fine.setFineId(System.currentTimeMillis());
        fine.setBorrowId(borrow.getBorrowId());
        fine.setUserId(borrow.getUserId());
        fine.setBookId(borrow.getBookId());
        fine.setDueDate(borrow.getDueDate());
        fine.setReturnDate(borrow.getReturnDate());
        fine.setLateDays((int) days);
        fine.setFineAmount(days * 10);

        return repository.save(fine);
    }
    
}