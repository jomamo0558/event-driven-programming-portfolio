package edu.portfolio.week10.university.model;

public record Program(int id, String name, int requiredUnits) {
    public Program {
        if (id < 0 || name == null || name.isBlank() || requiredUnits <= 0)
            throw new IllegalArgumentException("Program needs a name and positive required units");
    }
    @Override public String toString() { return name; }
}
