package com.archivalia.fineservice.feign;

import com.archivalia.fineservice.dto.Borrow;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "borrow-service")
public interface BorrowClient {

    @GetMapping("/borrows/{id}")
    Borrow getBorrow(@PathVariable("id") Long id);
}