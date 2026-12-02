package edu.portfolio.week02.refactor;

import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/** Refactored subject: depends on the observer contract, never on display classes. */
public final class DataModel {
    private final CopyOnWriteArrayList<DataObserver> observers = new CopyOnWriteArrayList<>();
    private int value;
    public void addObserver(DataObserver observer) { observers.addIfAbsent(Objects.requireNonNull(observer)); }
    public boolean removeObserver(DataObserver observer) { return observers.remove(observer); }
    public int value() { return value; }
    public void setValue(int value) { this.value = value; for (DataObserver o : observers) o.onDataChanged(value); }
}
