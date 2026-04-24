package com.example.login.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.login.model.Transaction;
import com.example.login.repository.TransactionRepository;
import com.example.login.service.TransactionService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/transaction")
public class TransactionController {

    @Autowired
    private TransactionRepository repo;

    @PostMapping("/add")
    public Transaction add(@RequestBody Transaction t) {
        return repo.save(t);
    }

    @GetMapping("/all")
    public List<Transaction> getAll() {
        return repo.findAll();
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        repo.deleteById(id);
        return "Deleted";
    }
}