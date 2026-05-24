package com.devgroup.user_service.Service;

import com.devgroup.user_service.Entity.User;
import com.devgroup.user_service.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


    public String saveData(User user){
        userRepository.save(user);
        return "Save data successfully";
    }

    public User findByUserId(Long id){
        Optional <User> userOptional = userRepository.findById(id);
        return userOptional.orElse(null);
    }


}
