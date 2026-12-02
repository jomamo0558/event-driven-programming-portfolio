package edu.portfolio.week02.refactor;
public final class BarChartDisplay implements DataObserver { @Override public void onDataChanged(int value) { System.out.println("Bar chart height: " + value); } }
