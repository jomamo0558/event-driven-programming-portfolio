package edu.portfolio.week02;

import edu.portfolio.week02.weather.*;
import edu.portfolio.week02.refactor.DataModel;
import java.util.ArrayList;
import java.util.List;

/** Dependency-free deterministic checks; run with assertions enabled. */
public final class ObserverChecks {
    private ObserverChecks() {}
    public static void main(String[] args) {
        weatherRegistrationPushAndRemoval(); invalidMeasurementRejected(); refactoredObserversAreIndependent();
        System.out.println("ObserverChecks: all checks passed");
    }
    private static void weatherRegistrationPushAndRemoval() {
        WeatherData subject = new WeatherData(); List<WeatherSnapshot> first = new ArrayList<>(); List<WeatherSnapshot> second = new ArrayList<>();
        Observer a = first::add, b = second::add;
        subject.notifyObservers(); assert first.isEmpty() : "empty subject should be a no-op";
        subject.registerObserver(a); subject.registerObserver(a); subject.registerObserver(b);
        assert subject.observerCount() == 2 : "duplicate registration must not duplicate callbacks";
        subject.setMeasurements(18, 45, 1008);
        assert first.size() == 1 && second.size() == 1 : "push should reach both observers";
        assert first.get(0).temperatureCelsius() == 18;
        assert subject.removeObserver(a); assert !subject.removeObserver(a);
        subject.setMeasurements(19, 50, 1009);
        assert first.size() == 1 && second.size() == 2 : "removed observer receives no later event";
    }
    private static void invalidMeasurementRejected() {
        boolean rejected = false; try { new WeatherData().setMeasurements(20, 101, 1000); }
        catch (IllegalArgumentException expected) { rejected = true; }
        assert rejected : "humidity outside its domain must be rejected";
    }
    private static void refactoredObserversAreIndependent() {
        DataModel model = new DataModel(); List<Integer> a = new ArrayList<>(), b = new ArrayList<>();
        model.addObserver(a::add); model.addObserver(b::add); model.setValue(7);
        assert a.equals(List.of(7)) && b.equals(List.of(7));
    }
}
