package edu.portfolio.week02.weather;

public final class StatisticsDisplay implements Observer {
    private double min = Double.POSITIVE_INFINITY, max = Double.NEGATIVE_INFINITY;
    private int readings;
    @Override public void update(WeatherSnapshot s) {
        min = Math.min(min, s.temperatureCelsius()); max = Math.max(max, s.temperatureCelsius()); readings++;
        System.out.printf("[Statistics] readings=%d, min=%.1f °C, max=%.1f °C%n", readings, min, max);
    }
    public int readings() { return readings; }
    public double min() { return min; }
    public double max() { return max; }
}
