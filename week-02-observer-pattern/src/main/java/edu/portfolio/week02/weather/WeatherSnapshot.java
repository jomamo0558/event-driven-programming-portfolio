package edu.portfolio.week02.weather;

/** Immutable, validated measurement value shared in a notification. */
public record WeatherSnapshot(double temperatureCelsius, double humidityPercent, double pressureHpa) {
    public WeatherSnapshot {
        if (!Double.isFinite(temperatureCelsius) || !Double.isFinite(humidityPercent) || !Double.isFinite(pressureHpa))
            throw new IllegalArgumentException("Measurements must be finite");
        if (humidityPercent < 0 || humidityPercent > 100) throw new IllegalArgumentException("Humidity must be 0..100");
        if (pressureHpa <= 0) throw new IllegalArgumentException("Pressure must be positive");
    }
}
