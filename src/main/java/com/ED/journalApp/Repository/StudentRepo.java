package com.ED.journalApp.Repository;

import com.ED.journalApp.Entity.JournalEntry;
import com.ED.journalApp.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {
}
