package com.devgroup.Book_service.Repository;

import com.devgroup.Book_service.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book , Long> {

}
