package edu.portfolio.week10.university.dao;

import edu.portfolio.week10.university.model.*;
import java.util.List;

/** Persistence boundary. Controllers depend on this interface, not on SQL or MySQL. */
public interface UniversityDao {
    List<Program> findPrograms() throws Exception;
    List<Student> findStudents() throws Exception;
    void saveStudent(String registrationNumber, String firstName, String lastName, String email, Integer programId) throws Exception;
    int countStudents() throws Exception;
}
