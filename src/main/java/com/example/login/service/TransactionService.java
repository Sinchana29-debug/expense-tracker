package com.example.login.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.login.model.Transaction;
import com.example.login.repository.TransactionRepository;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repo;

    public Transaction addExpense(Transaction exp) {
        return repo.save(exp);
    }

    public List<Transaction> getAllExpenses() {
        return repo.findAll();
    }

    public void deleteExpense(int id) {
        repo.deleteById(id);
    }
}