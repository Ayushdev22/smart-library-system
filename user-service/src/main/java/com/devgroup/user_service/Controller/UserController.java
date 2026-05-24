package com.devgroup.user_service.Controller;

import com.devgroup.user_service.Entity.User;
import com.devgroup.user_service.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")

public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/save")
    public String create(@RequestBody User user){
        String response  = userService.saveData(user);
        return response ;
    }
    @GetMapping("/get/{id}")
    public User getUser(@PathVariable Long id){
        return userService.findByUserId(id);
    }

}
