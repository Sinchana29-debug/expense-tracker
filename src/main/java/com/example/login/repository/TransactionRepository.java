package com.example.login.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.login.model.Transaction;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Integer> {

    // Get all transactions by type (INCOME / EXPENSE)
    List<Transaction> findByType(String type);

    // Get transactions by category
    List<Transaction> findByCategory(String category);

    // Optional: Get transactions by date
    List<Transaction> findByDate(String date);

}