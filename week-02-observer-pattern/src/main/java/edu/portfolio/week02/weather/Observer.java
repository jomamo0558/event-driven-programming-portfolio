package edu.portfolio.week02.weather;

/** A recipient of a weather measurement update (push contract). */
@FunctionalInterface
public interface Observer {
    void update(WeatherSnapshot snapshot);
}
