package edu.portfolio.week02.weather;

/** Registration contract for publishers of weather snapshots. */
public interface Subject {
    void registerObserver(Observer observer);
    boolean removeObserver(Observer observer);
    void notifyObservers();
}
