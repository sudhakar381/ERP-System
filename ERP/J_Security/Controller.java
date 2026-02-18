package com.example.ERP.J_Security;

import com.example.ERP.J_Security.User.Model.User;
import com.example.ERP.J_Security.User.Repository.UserRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    UserRepository userRepository;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/create-user")
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }

}
