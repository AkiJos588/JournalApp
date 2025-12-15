package com.ED.journalApp.Repository;

import com.ED.journalApp.Entity.JournalEntry;
import com.ED.journalApp.Entity.Laptop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LaptopRepo extends JpaRepository<Laptop,Integer> {
}
