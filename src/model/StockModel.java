package model;

import java.time.LocalDate;
import java.util.List;

/**
 * Represents the model of the stock application, which contains the available stocks as well as
 * the portfolios created by the user.
 */
public interface StockModel {
  /**
   * Returns the dollar amount (in double) of the gain or loss of the value of the given stock.
   *
   * @param stock the ticker of the stock we are checking
   * @param start represents the start date of the period we are evaluating
   * @param end   represents the end date of the period we are evaluating
   * @return the gain or loss
   */
  public double changeOverTime(String stock, LocalDate start, LocalDate end);

  /**
   * Returns the x-day moving average of the given stock based on the start day and the x-value.
   *
   * @param stock the stock we are examining
   * @param date  the date of the x day moving average
   * @param x     the number of days past the date for determining the average
   * @return the average stock price of the last x days from the given date
   */
  public double movingAverage(String stock, LocalDate date, int x);

  /**
   * Returns a list of the days which are x-day crossovers in the given periods of the given stock.
   *
   * @param stock the stock we are examining
   * @param start the start date of the crossover period
   * @param end   the end date of the crossover period
   * @param x     the x-value for the moving average
   * @return a list of the days with x-day crossovers in this period
   */
  public List<LocalDate> crossovers(String stock, LocalDate start, LocalDate end, int x);

  /**
   * Creates a new SimplePortfolioImpl object and stores it with the given name as the key.
   *
   * @param name name of the portfolio
   */
  public void createPortfolio(String name);

  /**
   * Gets the value of the designated portfolio on the given date.
   *
   * @param name the name of the portfolio
   * @param date the date on which to get stock prices
   * @return the total value of this portfolio on said date
   */
  public double portfolioValue(String name, LocalDate date);
}
