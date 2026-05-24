package com.devgroup.Card_service.Sevice;

import com.devgroup.Card_service.Entity.Card;
import com.devgroup.Card_service.Repository.CardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CardService {

    @Autowired

    private CardRepository cardRepository ;

    public Card createCard(Long userId){

        Card card = new Card();
        card.setUserId(userId);

        card.setCardNumber(generatedCard());

        return cardRepository.save(card);
    }
    private String generatedCard(){
        return "CARD-" + UUID.randomUUID().toString().substring(0,8);
    }

}
