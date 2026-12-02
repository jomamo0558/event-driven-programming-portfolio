package edu.portfolio.week02.weather;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/** Concrete subject. Snapshot iteration permits safe registration changes during callbacks. */
public final class WeatherData implements Subject {
    private final CopyOnWriteArrayList<Observer> observers = new CopyOnWriteArrayList<>();
    private volatile WeatherSnapshot latest;

    @Override public void registerObserver(Observer observer) { observers.addIfAbsent(Objects.requireNonNull(observer)); }
    @Override public boolean removeObserver(Observer observer) { return observers.remove(observer); }
    public int observerCount() { return observers.size(); }
    public WeatherSnapshot latest() { return latest; }

    public void setMeasurements(double temperature, double humidity, double pressure) {
        latest = new WeatherSnapshot(temperature, humidity, pressure);
        notifyObservers();
    }

    @Override public void notifyObservers() {
        WeatherSnapshot snapshot = latest;
        if (snapshot == null) return; // no measurement yet: safe no-op
        for (Observer observer : List.copyOf(observers)) observer.update(snapshot);
    }
}
