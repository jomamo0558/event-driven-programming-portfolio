package edu.portfolio.week02.weather;

public final class CurrentConditionsDisplay implements Observer {
    @Override public void update(WeatherSnapshot s) {
        System.out.printf("[Current] %.1f °C, humidity %.1f%% (%s)%n", s.temperatureCelsius(), s.humidityPercent(), s.pressureHpa() + " hPa");
    }
}
