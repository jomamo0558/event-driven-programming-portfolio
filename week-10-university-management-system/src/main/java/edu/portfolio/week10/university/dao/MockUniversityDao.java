package edu.portfolio.week10.university.dao;

import edu.portfolio.week10.university.model.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/** Deterministic in-memory demo data. Every record is fictional and explicitly synthetic. */
public final class MockUniversityDao implements UniversityDao {
    private final List<Program> programs=List.of(new Program(1,"Bachelor of Computer Science",56),new Program(2,"Diploma in IT",24));
    private final List<Student> students=new ArrayList<>(List.of(
        new Student(1,"SYN-1001","Avery","Example","avery.example@example.invalid","Bachelor of Computer Science"),
        new Student(2,"SYN-1002","Jordan","Sample","jordan.sample@example.invalid","Diploma in IT")));
    private final AtomicInteger ids=new AtomicInteger(3);
    public synchronized List<Program> findPrograms(){ return List.copyOf(programs); }
    public synchronized List<Student> findStudents(){ return List.copyOf(students); }
    public synchronized void saveStudent(String reg,String first,String last,String email,Integer programId) {
        if(students.stream().anyMatch(s->s.getRegistrationNumber().equalsIgnoreCase(reg))) throw new IllegalArgumentException("Registration number already exists");
        String program=programs.stream().filter(p->Objects.equals(p.id(),programId)).map(Program::name).findFirst().orElse("Unassigned");
        students.add(new Student(ids.getAndIncrement(),reg,first,last,email,program));
    }
    public synchronized int countStudents(){ return students.size(); }
}
