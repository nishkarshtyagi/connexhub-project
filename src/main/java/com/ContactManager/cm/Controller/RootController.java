package com.ContactManager.cm.Controller;

import com.ContactManager.cm.entities.User;
import com.ContactManager.cm.helpers.getEmailOfLoggedInUser;
import com.ContactManager.cm.services.Userservices;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.security.Principal;

@ControllerAdvice
public class RootController {
    @Autowired
    Userservices userservices;
    @Autowired
    getEmailOfLoggedInUser loggedin;
    Logger logger = LoggerFactory.getLogger(RootController.class);

    @ModelAttribute
    public void addLoggedInUser(Model model, Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {

            Object principal=authentication.getPrincipal();


                String name = loggedin.getEmail(authentication);

                User user = userservices.findByEmail(name);
                model.addAttribute("loggedin", user);
                logger.info("User is logged in: " + name);

        } else {
            model.addAttribute("loggedin", null);
        }

    }
}
