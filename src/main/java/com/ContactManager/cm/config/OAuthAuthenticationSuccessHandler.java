package com.ContactManager.cm.config;

import com.ContactManager.cm.entities.Providers;
import com.ContactManager.cm.entities.User;
import com.ContactManager.cm.repository.UserRepositories;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.RedirectStrategy;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Component
public class OAuthAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    @Autowired
            UserRepositories userRepositories;
    Logger logger= LoggerFactory.getLogger(OAuthAuthenticationSuccessHandler.class);
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {

        logger.info("OAuthAuthenticationSuccessHandler");

        OAuth2AuthenticationToken principal = (OAuth2AuthenticationToken) authentication;

        String authorizedClientRegistrationId = principal.getAuthorizedClientRegistrationId();


        DefaultOAuth2User user = (DefaultOAuth2User) principal.getPrincipal();

        if(authorizedClientRegistrationId.equalsIgnoreCase("google"))
        {
            User user1=new User();
            user1.setEmail(user.getAttribute("email").toString());
            user1.setId(UUID.randomUUID().toString());
            user1.setUsername(user.getAttribute("name").toString());
            user1.setProfilePic(user.getAttribute("picture").toString());
            user1.setPassword("abc");
            user1.setPhoneNumber("1234567891");
            user1.setProvider(Providers.GOOGLE);
            user1.setEnabled(true);

            user1.setEmailVerified(true);
            user1.setProviderId(user.getName());
            user1.setRoles(List.of("ROLE_USER"));
            user1.setAbout("This account is created using google");
            User user2=userRepositories.findByEmail(user.getAttribute("email").toString()).orElse(null);
            if(user2==null)
            {
                userRepositories.save(user1);
            }

        }
        else if(authorizedClientRegistrationId.equalsIgnoreCase("github")){

            User user1=new User();
            String email=user.getAttribute("email")!=null?user.getAttribute("email").toString():user.getAttribute("login").toString()+"@gmail.com";
            user1.setEmail(email);
            user1.setId(UUID.randomUUID().toString());
            String name=user.getAttribute("login")!=null?user.getAttribute("login").toString():"";
            user1.setUsername(name);
            String picture=user.getAttribute("avtar_url")!=null?user.getAttribute("avtar_url").toString():"";
            user1.setProfilePic(picture);
            user1.setPassword("abc");
            user1.setPhoneNumber("19999999999");
            user1.setProvider(Providers.GOOGLE);
            user1.setEnabled(true);

            user1.setEmailVerified(true);
            user1.setProviderId(user.getName());
            user1.setRoles(List.of("ROLE_USER"));
            user1.setAbout("This account is created using github");

            User user2=userRepositories.findByEmail(user1.getEmail()).orElse(null);
            if(user2==null)
            {
                userRepositories.save(user1);
            }
        }





        new DefaultRedirectStrategy().sendRedirect(request,response,"/user/profile");
    }
}
