package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * A class that represents a specific stock with a list of dates on which that stock was open and
 * a corresponding list of StockState objects to represent price values of one share of that stock
 * on that respective day.
 */
public class SimpleStock implements Stock {
  private final String name;
  private final List<LocalDate> dates;
  private final List<StockState> states;

  /**
   * Constructs a SimpleStock object with the given list of dates, list of states, and name.
   *
   * @param dates the dates on which this stock was open
   * @param states the state of the stock on those respective days
   * @param name the ticker of the stock
   */
  protected SimpleStock(List<LocalDate> dates, List<StockState> states, String name) {
    this.dates = dates;
    this.states = states;
    this.name = name;
  }

  @Override
  public double xDayMovingAverage(LocalDate date, int xDays) {
    if (xDays <= 0) {
      throw new IllegalArgumentException("X must be a positive value");
    }
    if (!this.dates.contains(date)) {
      throw new IllegalArgumentException(this.name + " was not open on " + date);
    }
    int index = this.dates.indexOf(date);
    if (this.dates.size() <= index + xDays - 1) {
      throw new IllegalArgumentException("X-day value exceeds existing stock data");
    }
    double sum = 0;
    for (int i = index; i < index + xDays; i++) {
      sum += this.getClosingPrice(this.dates.get(i));
    }
    return sum / xDays;
  }

  @Override
  public List<LocalDate> xDayCrossovers(LocalDate start, LocalDate end, int xDays) {
    if (!this.dates.contains(start)) {
      throw new IllegalArgumentException(this.name + " was not open on " + start);
    }
    if (!this.dates.contains(end)) {
      throw new IllegalArgumentException(this.name + " was not open on " + end);
    }
    if (xDays <= 0) {
      throw new IllegalArgumentException("X must be a positive value");
    }
    List<LocalDate> crossovers = new ArrayList<LocalDate>();
    for (int i = this.dates.indexOf(start); i >= this.dates.indexOf(end); i--) {
      LocalDate date = this.dates.get(i);
      if (this.getClosingPrice(date) > this.xDayMovingAverage(date, xDays)) {
        crossovers.add(date);
      }
    }
    return crossovers;
  }

  @Override
  public double getClosingPrice(LocalDate date) {
    if (!this.dates.contains(date)) {
      throw new IllegalArgumentException(this.name + " was not open on " + date);
    }
    return this.states.get(this.dates.indexOf(date)).getClosePrice();
  }

  @Override
  public String getName() {
    return name;
  }

  @Override
  public LocalDate firstDayOpen() {
    return this.dates.get(this.dates.size() - 1);
  }
}
