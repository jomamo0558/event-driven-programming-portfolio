package edu.portfolio.week10.university.dao;

import edu.portfolio.week10.university.db.DatabaseUtil;
import edu.portfolio.week10.university.model.*;
import java.sql.*;
import java.util.*;

/** Prepared-statement JDBC implementation of the persistence boundary. */
public final class JdbcUniversityDao implements UniversityDao {
    public List<Program> findPrograms() throws SQLException {
        String sql = "SELECT program_id, program_name, required_units FROM programs ORDER BY program_name";
        try (Connection c=DatabaseUtil.getConnection(); PreparedStatement s=c.prepareStatement(sql); ResultSet r=s.executeQuery()) {
            List<Program> rows=new ArrayList<>(); while(r.next()) rows.add(new Program(r.getInt(1),r.getString(2),r.getInt(3))); return rows;
        }
    }
    public List<Student> findStudents() throws SQLException {
        String sql = "SELECT s.student_id,s.registration_number,s.first_name,s.last_name,s.email,COALESCE(p.program_name,'Unassigned') program_name FROM students s LEFT JOIN programs p ON p.program_id=s.program_id ORDER BY s.last_name,s.first_name,s.student_id";
        try (Connection c=DatabaseUtil.getConnection(); PreparedStatement s=c.prepareStatement(sql); ResultSet r=s.executeQuery()) {
            List<Student> rows=new ArrayList<>(); while(r.next()) rows.add(new Student(r.getInt("student_id"),r.getString("registration_number"),r.getString("first_name"),r.getString("last_name"),r.getString("email"),r.getString("program_name"))); return rows;
        }
    }
    public void saveStudent(String reg,String first,String last,String email,Integer programId) throws SQLException {
        String sql="INSERT INTO students (registration_number,first_name,last_name,email,program_id) VALUES (?,?,?,?,?)";
        try(Connection c=DatabaseUtil.getConnection(); PreparedStatement s=c.prepareStatement(sql)) {
            s.setString(1,reg); s.setString(2,first); s.setString(3,last); s.setString(4,email);
            if(programId==null) s.setNull(5,Types.INTEGER); else s.setInt(5,programId); s.executeUpdate();
        }
    }
    public int countStudents() throws SQLException {
        try(Connection c=DatabaseUtil.getConnection(); PreparedStatement s=c.prepareStatement("SELECT COUNT(*) FROM students"); ResultSet r=s.executeQuery()) { r.next(); return r.getInt(1); }
    }
}
