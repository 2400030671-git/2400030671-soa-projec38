package com.archivalia.borrowservice.repository;

import com.archivalia.borrowservice.entity.Borrow;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowRepository extends JpaRepository<Borrow, Long> {

}