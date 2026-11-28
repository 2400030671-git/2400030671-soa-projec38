package com.archivalia.borrowservice.feign;

import com.archivalia.borrowservice.dto.Book;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "book-service")
public interface BookClient {

    @GetMapping("/books/{id}")
    Book getBook(@PathVariable("id") Long id);

    @PutMapping("/books/{id}")
    Book updateBook(@PathVariable("id") Long id,
                    @RequestBody Book book);
}