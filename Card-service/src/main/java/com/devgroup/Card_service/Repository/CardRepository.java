package com.devgroup.Card_service.Repository;

import com.devgroup.Card_service.Entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CardRepository extends JpaRepository<Card , Long> {
}
