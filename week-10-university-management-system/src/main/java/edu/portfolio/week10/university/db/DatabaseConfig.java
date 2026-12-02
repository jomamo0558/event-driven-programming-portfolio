package edu.portfolio.week10.university.db;

/** Environment-only configuration; no credential defaults are embedded in source. */
public record DatabaseConfig(String url, String user, String password) {
    public static DatabaseConfig fromEnvironment() {
        String url = System.getenv("UNIVERSITY_DB_URL");
        String user = System.getenv("UNIVERSITY_DB_USER");
        String password = System.getenv("UNIVERSITY_DB_PASSWORD");
        if (url == null || url.isBlank() || user == null || user.isBlank() || password == null)
            throw new IllegalStateException("Set UNIVERSITY_DB_URL, UNIVERSITY_DB_USER and UNIVERSITY_DB_PASSWORD (see .env.example)");
        return new DatabaseConfig(url, user, password);
    }
}
