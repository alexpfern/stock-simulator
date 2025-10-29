package model;

import java.time.LocalDate;
import java.util.List;

/**
 * Represents a Stock object, capable of returning its own worth, gain, and/or loss over a
 * period of time.  Each Stock object represents 1 share.
 */
public interface Stock {
  /**
   * Returns the x-day moving average for this stock on a certain date, meaning the average stock
   * price of the last X days from that date, including that date.
   *
   * @param date  represents the date at which the movingAverage calculation period starts
   * @param xDays represents the number of days used to calculate this moving average
   * @return the x-day moving average
   */
  public double xDayMovingAverage(LocalDate date, int xDays);

  /**
   * Finds and returns every day for which this stock had an x-day crossover, which means that the
   * closing day price was greater than the x day moving average.
   *
   * @param start represents the starting date of the date range we examine for crossover
   * @param end   represents the end date of the date range we examine for crossover
   * @param xDays represents the number of days used to calculate this moving average
   * @return a list of Dates containing every x-day crossover in the specified period.
   */
  public List<LocalDate> xDayCrossovers(LocalDate start, LocalDate end, int xDays);

  /**
   * Returns the closing price for this stock on the given date.
   *
   * @param date a date when this stock was open
   * @return the closing price of this stock on this date
   */
  public double getClosingPrice(LocalDate date);

  /**
   * Returns the ticker value of this stock.
   *
   * @return this stock's ticker value
   */
  public String getName();

  /**
   * Returns the earliest date on which this stock was open.
   *
   * @return the earliest date on which this stock was open
   */
  public LocalDate firstDayOpen();
}
