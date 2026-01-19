package com.example.oauthoidc;

import com.example.LoginComponent.LoginModel.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    User user1 = new User(1L, "Vishnu", "Priya", "Pune");
    @GetMapping(path="/home")
    public String home() {
        return user1.toString();
    }
}
