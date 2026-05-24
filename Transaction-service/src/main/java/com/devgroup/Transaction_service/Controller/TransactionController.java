package com.devgroup.Transaction_service.Controller;

import com.devgroup.Transaction_service.Entity.Transaction;
import com.devgroup.Transaction_service.Service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService ;

    @PostMapping("/issue")
    public Transaction issueBook(@RequestBody Transaction transaction){
        return transactionService.issueBook(transaction);
    }

    @PostMapping("/return/{id}")
    public Transaction returnBook(@PathVariable Long id){
        return transactionService.returnBook(id);
    }
}
