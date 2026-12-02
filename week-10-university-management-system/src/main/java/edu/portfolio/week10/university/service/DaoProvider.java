package edu.portfolio.week10.university.service;

import edu.portfolio.week10.university.dao.*;

/** Select demo mode explicitly for credential-free use; MySQL is the normal mode. */
public final class DaoProvider {
    private DaoProvider() { }
    public static UniversityDao create() {
        boolean demo = Boolean.getBoolean("university.demo")
                || Boolean.parseBoolean(System.getenv().getOrDefault("UNIVERSITY_DEMO", "false"));
        return demo ? new MockUniversityDao() : new JdbcUniversityDao();
    }
}
