package com.ED.journalApp.controller;

import com.ED.journalApp.ApiResponse.QuotesResponse;
import com.ED.journalApp.Entity.User;
import com.ED.journalApp.Error.NotFound;
import com.ED.journalApp.Utils.JwtUtils;
import com.ED.journalApp.service.EmailService;
import com.ED.journalApp.service.QuotesService;
import com.ED.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    UserService userService;

    @Autowired
    EmailService emailService;

    @Autowired
    JwtUtils jwtUtils;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    QuotesService quotesService;



     @GetMapping("/health")
     public String healthCheck()
     {
         return "OK";
     }

    @PostMapping("signup")
    public User createUser(@RequestBody User user)
    {
        return userService.saveNewuser(user);

    }

    @PostMapping("/login")
    public String loginUser(@RequestBody User user)
    {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
           return jwtUtils.generateToken(user.getUsername());
        } catch (Exception e) {
            throw new NotFound("Incorrect UserDetails");
        }


    }



    @GetMapping("/quote")
    public ResponseEntity<?> greeting()
    {
        String greetings="";
        String to="akhiljoshi828@gmail.com";
        String body="Hello. Welcome to Journal App";
        String subject="Onboarding Mail";
        int range=31-1+1;
        int random=(int)(Math.random()*range+1);
        QuotesResponse quotes = quotesService.getQuotes(String.valueOf(random));
        String quote=quotes.getQuote();
        if(quote!=null)
            greetings=", \nQuote of the day:"+quote;
        emailService.sendEmail(to,subject,body);
        return new ResponseEntity<>("Hi User"+greetings, HttpStatus.OK);
    }

}
