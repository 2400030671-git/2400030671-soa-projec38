package com.archivalia.fineservice.repository;

import com.archivalia.fineservice.entity.Fine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FineRepository extends JpaRepository<Fine, Long> {
}