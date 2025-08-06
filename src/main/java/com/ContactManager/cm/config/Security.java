package com.ContactManager.cm.config;

import com.ContactManager.cm.services.security.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class Security {

    @Autowired
    OAuthAuthenticationSuccessHandler oAuthAuthenticationSuccessHandler;
    @Autowired
    CustomUserDetailsService customUserDetailsService;


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf(customize->customize.disable())
                .authorizeHttpRequests(customize->customize.requestMatchers("/user/**").authenticated().anyRequest().permitAll())
                .formLogin(formlogin->{
                    formlogin.loginPage("/public/login")
                          .loginProcessingUrl("/authenticate")
                            .defaultSuccessUrl("/user/profile",true)
                            .failureForwardUrl("/public/login?error=true")
                            .usernameParameter("email")
                            .passwordParameter("password");
                })

                .oauth2Login(oauth->{
                    oauth.loginPage("/public/login");
                    oauth.successHandler(oAuthAuthenticationSuccessHandler);

                })
                .build();

    }

    @Bean
    public AuthenticationProvider authenticationProvider()
    {
        DaoAuthenticationProvider provider=new DaoAuthenticationProvider();
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
        provider.setUserDetailsService(customUserDetailsService);

        return provider;
    }
}
