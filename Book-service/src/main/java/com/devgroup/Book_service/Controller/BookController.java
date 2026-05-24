package com.devgroup.Book_service.Controller;

import com.devgroup.Book_service.Entity.Book;
import com.devgroup.Book_service.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookRepository bookRepository ;

    @PostMapping
    public Book saveData(@RequestBody Book book){
       return bookRepository.save(book);
    }
    @GetMapping("/{id}")
    public Book findData(@PathVariable Long id){
        return bookRepository.findById(id).orElse(null);
    }


}
