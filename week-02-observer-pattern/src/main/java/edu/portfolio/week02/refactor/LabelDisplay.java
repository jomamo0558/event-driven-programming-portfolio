package edu.portfolio.week02.refactor;
public final class LabelDisplay implements DataObserver { @Override public void onDataChanged(int value) { System.out.println("Label shows: " + value); } }
