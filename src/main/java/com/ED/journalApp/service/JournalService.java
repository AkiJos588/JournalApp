package com.ED.journalApp.service;

import com.ED.journalApp.Entity.JournalEntry;
import com.ED.journalApp.Entity.User;
import com.ED.journalApp.Repository.JournalRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JournalService {

    @Autowired
    JournalRepo journalRepo;

    @Autowired
    UserService userService;

    public List<JournalEntry> findAll()
    {
        return journalRepo.findAll();
    }

    public JournalEntry createEntry(JournalEntry entry, String username)
    {
        User userDB = userService.findByUsername(username);
        JournalEntry save = journalRepo.save(entry);
        userDB.getJournalEntries().add(save);
        userService.createEntry(userDB);
        return save;
    }

    public Optional<JournalEntry> findById(Long id)
    {
        return journalRepo.findById(id);

    }

    public String deleteById(Long id)
    {
        journalRepo.deleteById(id);
        return "ID deleted";
    }

    public JournalEntry updateEntry(Long id,JournalEntry entry)
    {
        JournalEntry entryDB = journalRepo.findById(id).orElse(null);
        if(entryDB!=null)
        {
            entryDB.setTitle(entry.getTitle()!=null && !entry.getTitle().equalsIgnoreCase(" ")?entry.getTitle():entryDB.getTitle());
            entryDB.setContent(entry.getContent()!=null && !entry.getContent().equalsIgnoreCase(" ")?entry.getContent():entryDB.getContent());
            return journalRepo.save(entryDB);
        }
        return null;
    }


}
