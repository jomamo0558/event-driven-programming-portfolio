package edu.portfolio.week02.comparison;

import java.util.Observable;
import java.util.Observer;

/**
 * Small compatibility exercise for the deprecated JDK Observer API.
 * Kept beside the custom Observer implementation so their trade-offs can be compared.
 */
@SuppressWarnings({"deprecation", "removal"})
public final class LegacyObserverDemo {
    private LegacyObserverDemo() { }

    private static final class WeatherStation extends Observable {
        void publish(double temperature, double humidity) {
            setChanged();
            notifyObservers(new Reading(temperature, humidity));
        }
    }

    private record Reading(double temperature, double humidity) { }

    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();
        Observer display = (source, value) -> {
            Reading reading = (Reading) value;
            System.out.printf("Display: %.1f C, %.1f%% humidity%n",
                    reading.temperature(), reading.humidity());
        };
        Observer logger = (source, value) ->
                System.out.println("Logger received a weather update.");

        station.addObserver(display);
        station.addObserver(logger);
        station.publish(24.5, 61.0);
        station.deleteObserver(logger);
        System.out.println("Logger detached; publishing another reading.");
        station.publish(25.0, 58.0);
    }
}
