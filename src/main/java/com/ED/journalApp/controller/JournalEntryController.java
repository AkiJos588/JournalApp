package com.ED.journalApp.controller;


import com.ED.journalApp.Entity.JournalEntry;
import com.ED.journalApp.Entity.User;
import com.ED.journalApp.Error.CreationFailure;
import com.ED.journalApp.Error.NotFound;
import com.ED.journalApp.service.JournalService;
import com.ED.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {


    @Autowired
    JournalService journalService;

    @Autowired
    UserService userService;


    @GetMapping()
    public ResponseEntity<?> getAllUserEntriesOfUser()
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User userDB = userService.findByUsername(username);
        List<JournalEntry> journalEntries = userDB.getJournalEntries();
        if(journalEntries!=null && !journalEntries.isEmpty())
            return new ResponseEntity<>(journalEntries,HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping()
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry entry)
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        try {
            JournalEntry entry1 = journalService.createEntry(entry,username);
            return new ResponseEntity<>(entry1,HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }


    }

    @GetMapping("/id/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id)
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.findByUsername(username);
        List<JournalEntry> list = user.getJournalEntries().stream().filter(x -> x.getId() == id).toList();
        if(!list.isEmpty()) {
            Optional<JournalEntry> byId = journalService.findById(id);
            return new ResponseEntity<>(byId.get(), HttpStatus.OK);
        }
        return  new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    @DeleteMapping("/id/{id}")
    public ResponseEntity<JournalEntry> deleteId(@PathVariable Long id)
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.findByUsername(username);
        List<JournalEntry> list = user.getJournalEntries().stream().filter(x -> x.getId() == id).toList();
        if(!list.isEmpty()) {
            journalService.deleteById(id);
            user.getJournalEntries().removeIf(x->x.getId()==id);
            userService.createEntry(user);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    @PutMapping("/id/{username}/{id}")
    public ResponseEntity<?> updateId(@PathVariable Long id,@RequestBody JournalEntry entry)
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.findByUsername(username);

        List<JournalEntry> list = user.getJournalEntries().stream().filter(x -> x.getId() == id).toList();
        if(!list.isEmpty()) {
            JournalEntry journalEntry = journalService.updateEntry(id, entry);
            return new ResponseEntity<>(journalEntry,HttpStatus.ACCEPTED);
        }
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }


}
