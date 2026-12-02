package edu.portfolio.week10.university.dao;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MockUniversityDaoTest {
    @Test void startsWithDeterministicSyntheticRowsAndPrograms() throws Exception {
        MockUniversityDao dao=new MockUniversityDao();
        assertEquals(2,dao.countStudents()); assertEquals(2,dao.findPrograms().size());
        assertTrue(dao.findStudents().get(0).getRegistrationNumber().startsWith("SYN-"));
        assertTrue(dao.findStudents().get(0).getEmail().endsWith(".invalid"));
    }
    @Test void savesAndRejectsDuplicateRegistration() throws Exception {
        MockUniversityDao dao=new MockUniversityDao();dao.saveStudent("SYN-1003","Taylor","Test","taylor@example.invalid",1);
        assertEquals(3,dao.countStudents());
        assertThrows(IllegalArgumentException.class,()->dao.saveStudent("SYN-1003","Other","Person","other@example.invalid",1));
    }
}
