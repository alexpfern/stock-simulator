package model;

import java.time.LocalDate;
import java.util.Map;

/**
 * This interface holds the methods for a dated stock model object, allowing for dated portfolios
 * to be created, stored, and altered, and for information about stocks to be accessed.
 */
public interface DatedStockModel extends StockModel {
  /**
   * Buys the given amount of shares of the given stock in the given portfolio on the given date.
   *
   * @param name the name of the portfolio
   * @param stock  the stock for which shares are being bought
   * @param shares the number of shares being bought
   * @param date the date on which to purchase these stocks
   */
  public void buyShares(String name, String stock, int shares, LocalDate date);

  /**
   * Sells the given amount of shares of the given stock from the given portfolio on the given
   * date.
   *
   * @param name the name of the portfolio
   * @param stock  the stock for which shares are being bought
   * @param shares the number of shares being bought
   * @param date the date on which to purchase these stocks
   */
  public void sellShares(String name, String stock, double shares, LocalDate date);

  /**
   * Gets the composition of the given portfolio, more specifically the stocks present and their
   * respective number of shares, on the given date.
   *
   * @param name the name of the portfolio
   * @param date the date on which to get the composition
   * @return a map of the names of the present stocks and their respective number of shares
   */
  public Map<String, Double> portComposition(String name, LocalDate date);

  /**
   * Gets the value distribution of the given portfolio, more specifically the stocks present and
   * their respective monetary values, on the given date.
   *
   * @param name the name of the portfolio
   * @param date the date on which to get the composition
   * @return a map of the names of the present stocks and their respective monetary values
   */
  public Map<String, Double> portValueDistribution(String name, LocalDate date);

  /**
   * Rebalances the given portfolio on the given date so that the value distribution of its stocks
   * matches the given weights.
   *
   * @param name the name of the portfolio
   * @param date the date on which to rebalance the portfolio
   * @param weights the desired weights of the existing stocks in that portfolio on that date
   */
  public void rebalance(String name, LocalDate date, Map<String, Integer> weights);

  /**
   * Saves the given portfolio as a readable text file in a unique format at the given path to be
   * retrieved and used later.
   *
   * @param name the portfolio to save
   * @param path the path at which to save the portfolio file
   */
  public void savePortfolio(String name, String path);

  /**
   * Reads the portfolio file at the given path and loads it into this model.
   *
   * @param path the path of the portfolio file
   */
  public String loadPortfolio(String path);

  /**
   * Builds a bar chart representing the value of the portfolio between two dates.
   *
   * @param name the name of the portfolio
   * @param start the start date
   * @param end the end date
   */
  public String buildBarChart(String name, LocalDate start, LocalDate end);
}
