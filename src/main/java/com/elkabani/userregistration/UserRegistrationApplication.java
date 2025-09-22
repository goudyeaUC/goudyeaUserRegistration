package com.elkabani.userregistration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class UserRegistrationApplication {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(UserRegistrationApplication.class, args);
        var userService = context.getBean(UserService.class);
        userService.registerUser(new User(3L, "Bruce Wayne",  "bwayne@example.com", "password123"));
        userService.registerUser(new User(4L, "Tony Stark",  "tstark@example.com", "password456"));
        userService.registerUser(new User(3L, "Bruce Wayne",  "bwayne@example.com", "password123"));
    }

}
