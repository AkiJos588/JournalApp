package com.ED.journalApp.controller;

import com.ED.journalApp.ApiResponse.QuotesResponse;
import com.ED.journalApp.Entity.User;
import com.ED.journalApp.service.QuotesService;
import com.ED.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;

    @Autowired
    QuotesService quotesService;

    private final PasswordEncoder passwordEncoder=new BCryptPasswordEncoder();


    @GetMapping("fetch-all")
    public List<User> getAllUser()
    {
        return userService.findAll();
    }


    @PutMapping
    public User updateUser(@RequestBody User user)
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User userDB = userService.findByUsername(username);
        userDB.setUsername(user.getUsername());
        userDB.setPassword(passwordEncoder.encode(user.getPassword()));
        userService.createEntry(userDB);
        return userDB;

    }

    @GetMapping
    public ResponseEntity<?> greeting()
    {
        Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
        String greetings="";
        int range=31-1+1;
        int random=(int)(Math.random()*range+1);
        QuotesResponse quotes = quotesService.getQuotes(String.valueOf(random));
        String quote=quotes.getQuote();
        if(quote!=null)
            greetings=", \nQuote of the day:"+quote;
        return new ResponseEntity<>("Hi"+authentication.getName()+greetings, HttpStatus.OK);
    }









}
