package com.ContactManager.cm.helpers;

import com.ContactManager.cm.entities.User;
import com.ContactManager.cm.services.Userservices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.method.P;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.OAuth2AuthenticatedPrincipal;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Component;

import java.security.Principal;
@Component
public class getEmailOfLoggedInUser {
    @Autowired
    Userservices userservices;
    public String getEmail(Authentication authentication)
    {
        if(authentication instanceof OAuth2AuthenticationToken)
        {
            OAuth2AuthenticationToken authentication1 = (OAuth2AuthenticationToken) authentication;
            String regid = authentication1.getAuthorizedClientRegistrationId();

            var oAuth2User=(OAuth2User)authentication1.getPrincipal();

            if(regid.equalsIgnoreCase("google"))
            {
                return oAuth2User.getAttribute("email").toString();
            }

            else {
                return oAuth2User.getAttribute("email")!=null?oAuth2User.getAttribute("email").toString():oAuth2User.getAttribute("login").toString()+"@gmail.com";
            }
        }
        else {
            String name = authentication.getName();
            System.out.println(name);
            User byUsername = userservices.findByUsername(name);
            System.out.println(byUsername.getEmail());
            return byUsername.getEmail();
        }
    }
}
