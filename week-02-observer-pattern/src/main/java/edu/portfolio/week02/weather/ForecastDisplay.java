package edu.portfolio.week02.weather;

public final class ForecastDisplay implements Observer {
    private double previousPressure = Double.NaN;
    @Override public void update(WeatherSnapshot s) {
        String forecast = Double.isNaN(previousPressure) || s.pressureHpa() == previousPressure ? "Steady conditions"
                : s.pressureHpa() > previousPressure ? "Pressure rising" : "Pressure falling";
        System.out.println("[Forecast] " + forecast); previousPressure = s.pressureHpa();
    }
}
