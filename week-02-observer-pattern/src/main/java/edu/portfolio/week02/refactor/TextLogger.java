package edu.portfolio.week02.refactor;
public final class TextLogger implements DataObserver { @Override public void onDataChanged(int value) { System.out.println("LOG: value changed to " + value); } }
