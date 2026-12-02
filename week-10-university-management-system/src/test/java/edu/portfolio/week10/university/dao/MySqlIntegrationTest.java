package edu.portfolio.week10.university.dao;

import edu.portfolio.week10.university.db.DatabaseUtil;
import edu.portfolio.week10.university.model.Program;
import edu.portfolio.week10.university.model.Student;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/** Opt-in integration test. Never targets a database unless explicitly enabled. */
class MySqlIntegrationTest {
    @Test
    void readsProgramsAndStudentsAndPersistsThenCleansAnIsolatedSyntheticRow() throws Exception {
        Assumptions.assumeTrue(Boolean.getBoolean("week10.mysql.integration"),
                "Set -Dweek10.mysql.integration=true to run against the configured MySQL database");
        assertNotNull(System.getenv("UNIVERSITY_DB_URL"), "UNIVERSITY_DB_URL must be set");
        assertNotNull(System.getenv("UNIVERSITY_DB_USER"), "UNIVERSITY_DB_USER must be set");
        assertNotNull(System.getenv("UNIVERSITY_DB_PASSWORD"), "UNIVERSITY_DB_PASSWORD must be set");

        JdbcUniversityDao dao = new JdbcUniversityDao();
        List<Program> programs = dao.findPrograms();
        List<Student> initialStudents = dao.findStudents();
        assertFalse(programs.isEmpty(), "Course schema should include sample programs");
        assertTrue(programs.stream().anyMatch(p -> p.name().equals("Bachelor of Computer Science")));

        String suffix = UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase();
        String registration = "INT-" + suffix;
        String email = "integration." + suffix.toLowerCase() + "@example.invalid";
        int before = dao.countStudents();
        try {
            dao.saveStudent(registration, "Integration", "Sample", email, programs.get(0).id());
            assertEquals(before + 1, dao.countStudents(), "Insert should be visible through a new DAO call");
            Student saved = dao.findStudents().stream()
                    .filter(s -> s.getRegistrationNumber().equals(registration))
                    .findFirst().orElseThrow();
            assertEquals("Integration", saved.getFirstName());
            assertEquals(programs.get(0).name(), saved.getProgramName());
            assertTrue(initialStudents.size() <= dao.countStudents());
            assertThrows(SQLException.class,
                    () -> dao.saveStudent(registration, "Duplicate", "Sample", "duplicate." + email, programs.get(0).id()),
                    "The unique registration-number constraint should reject duplicates");
        } finally {
            try (Connection connection = DatabaseUtil.getConnection();
                 PreparedStatement statement = connection.prepareStatement(
                         "DELETE FROM students WHERE registration_number = ? OR email = ?")) {
                statement.setString(1, registration);
                statement.setString(2, email);
                statement.executeUpdate();
            }
        }
        assertEquals(before, dao.countStudents(), "Test row should be removed after the test");
    }
}
