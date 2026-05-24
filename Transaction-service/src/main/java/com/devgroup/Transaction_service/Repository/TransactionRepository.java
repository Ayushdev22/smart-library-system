package com.devgroup.Transaction_service.Repository;

import com.devgroup.Transaction_service.Entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction , Long> {
}
