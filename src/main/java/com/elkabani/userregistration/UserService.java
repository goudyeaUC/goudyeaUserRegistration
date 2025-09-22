package com.elkabani.userregistration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("user")
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private NotificationService notificationService;

    public void registerUser(User user) {
        User checkUser=userRepository.findByEmail(user.getEmail());
        if (checkUser != null)
        {userRepository.save(user);
        notificationService.send("User registered","goudyea@mail.uc.edu");}
        else
        {
           notificationService.send("User already exists with email: " + user.getEmail(),"goudyea@mail,uc,edu");
        }
//This is a comment
    }
}

