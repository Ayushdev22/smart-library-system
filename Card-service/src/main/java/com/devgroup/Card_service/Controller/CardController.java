package com.devgroup.Card_service.Controller;

import com.devgroup.Card_service.Entity.Card;
import com.devgroup.Card_service.Sevice.CardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cards")
public class CardController {

    @Autowired
    private CardService cardService ;

    @PostMapping("/create/{userId}")

    public Card createCard(@PathVariable Long userId){
        return cardService.createCard(userId);
    }
}
