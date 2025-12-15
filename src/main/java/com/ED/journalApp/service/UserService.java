package com.ED.journalApp.service;

import com.ED.journalApp.Entity.JournalEntry;
import com.ED.journalApp.Entity.User;
import com.ED.journalApp.Repository.JournalRepo;
import com.ED.journalApp.Repository.UserRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final static Logger logger= LoggerFactory.getLogger(UserService.class);


    @Autowired
    UserRepo userRepo;


    private final PasswordEncoder passwordEncoder=new BCryptPasswordEncoder();

    public List<User> findAll()
    {
        return userRepo.findAll();
    }

    public User createEntry(User user)
    {
        return userRepo.save(user);
    }

    public User saveNewuser(User user)
    {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("User"));
        return userRepo.save(user);
    }

    public Optional<User> findById(int id)
    {
        return userRepo.findById(id);
    }

    public String deleteById(int id)
    {
        userRepo.deleteById(id);
        return "ID deleted";
    }

    public User findByUsername(String name)
    {
            return userRepo.findByUsername(name);
    }

}
