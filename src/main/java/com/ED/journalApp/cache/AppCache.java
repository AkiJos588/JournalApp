/*package com.ED.journalApp.cache;

import com.ED.journalApp.Entity.JournalConfig;
import com.ED.journalApp.Repository.JournalConfigRepo;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class AppCache {

    public Map<String,String> appCache=new HashMap<>();

    @Autowired
    JournalConfigRepo journalConfigRepo;

    @PostConstruct
    public void init()
    {
       List<JournalConfig> all = journalConfigRepo.findAll();
        for(JournalConfig config:all)
        {
            appCache.put(config.getKey(),config.getValue());
        }

    }

}*/
