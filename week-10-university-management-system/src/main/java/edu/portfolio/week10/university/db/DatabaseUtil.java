package edu.portfolio.week10.university.db;

import java.sql.*;

/** The only component that opens database connections. */
public final class DatabaseUtil {
    private DatabaseUtil() { }
    public static Connection getConnection() throws SQLException {
        DatabaseConfig config = DatabaseConfig.fromEnvironment();
        return DriverManager.getConnection(config.url(), config.user(), config.password());
    }
}
