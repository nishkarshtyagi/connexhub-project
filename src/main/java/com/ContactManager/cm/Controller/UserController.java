package com.ContactManager.cm.Controller;

import com.ContactManager.cm.entities.User;
import com.ContactManager.cm.helpers.getEmailOfLoggedInUser;
import com.ContactManager.cm.repository.UserRepositories;
import com.ContactManager.cm.services.Userservices;
import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;
import java.util.Optional;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    Userservices userservices;

    private Logger logger=org.slf4j.LoggerFactory.getLogger(this.getClass());

    //will add model to all controllers in this class


    //controller to access dashboard

    @GetMapping("/dashboard")
    public String userDashboard(Model model,Authentication authentication) {
        return "user/dashboard";
    }


    //controller to access profile

    @GetMapping("/profile")
    public String userProfile(Model model,Authentication authentication) {
        return "user/profile";
    }

    
}
