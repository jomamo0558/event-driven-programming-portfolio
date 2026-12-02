package edu.portfolio.week02.weather;

/** Deterministic synthetic observations; no live weather data is used. */
public final class WeatherStationMain {
    private WeatherStationMain() {}
    public static void main(String[] args) {
        WeatherData station = new WeatherData();
        var current = new CurrentConditionsDisplay(); var statistics = new StatisticsDisplay(); var forecast = new ForecastDisplay();
        station.registerObserver(current); station.registerObserver(statistics); station.registerObserver(forecast);
        System.out.println("Three displays registered; replaying synthetic measurements:");
        station.setMeasurements(25, 65, 1013); station.setMeasurements(28, 70, 1012); station.setMeasurements(22, 60, 1015);
        System.out.println("Removing forecast display; subsequent updates go to the remaining observers:");
        station.removeObserver(forecast); station.setMeasurements(20, 55, 1018);
    }
}
