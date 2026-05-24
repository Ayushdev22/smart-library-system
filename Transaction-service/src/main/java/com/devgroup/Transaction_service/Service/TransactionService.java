package com.devgroup.Transaction_service.Service;

import com.devgroup.Transaction_service.Entity.Transaction;
import com.devgroup.Transaction_service.Repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository ;

    public Transaction issueBook(Transaction t){

        // issue date set
        t.setIssueDate(LocalDate.now());

        // initially no fine
        t.setFine(0);

        return transactionRepository.save(t);
    }

    public Transaction returnBook(Long id){

        Transaction t = transactionRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Transaction not found")
        );

        // return date set
        t.setReturnDate(LocalDate.now());

        // calculate days
        long days = ChronoUnit.DAYS.between(
                t.getIssueDate(),
                t.getReturnDate()
        );

        // fine logic (7 days free)
        if(days > 7){
            double fine = (days - 7) * 10;
            t.setFine(fine);
        }

        return transactionRepository.save(t);
    }
}
