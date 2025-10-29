package model;

import java.time.LocalDate;
import java.util.Map;

/**
 * This represents a dated stock portfolio object, where the shares held within the portfolio are
 * bought or sold on specific dates. Thus, the value of a portfolio on a given date reflects only
 * the shares that would be present in that portfolio on that date.
 */
public interface DatedPortfolio extends Portfolio {
  /**
   * Buys the given amount of shares of the given stock for this portfolio on the given date.
   *
   * @param stock  the stock for which shares are being bought
   * @param shares the number of shares being bought
   * @param date the date on which to purchase these stocks
   */
  public void buySharesOf(Stock stock, int shares, LocalDate date);

  /**
   * Sells the given amount of shares of the given stock for this portfolio on the given date.
   *
   * @param stock  the stock for which shares are being sold
   * @param shares the number of shares being sold
   * @param date the date on which to sell these stocks
   */
  public void sellSharesOf(Stock stock, double shares, LocalDate date);

  /**
   * Gets the composition of this portfolio, more specifically the stocks present and their
   * respective number of shares, on the given date.
   *
   * @param date the date on which to get the composition
   * @return a map of the names of the present stocks and their respective number of shares
   */
  public Map<String, Double> composition(LocalDate date);

  /**
   * Gets the value distribution of this portfolio, more specifically the stocks present and their
   * respective monetary values, on the given date.
   *
   * @param date the date on which to get the composition
   * @return a map of the names of the present stocks and their respective monetary values
   */
  public Map<String, Double> valueDistribution(LocalDate date);

  /**
   * Rebalances the portfolio on the given date so that the value distribution matches the given
   * weights.
   *
   * @param date the date on which to rebalance the portfolio
   * @param weights the desired weights of the existing stocks in that portfolio on that date
   */
  public void rebalancePortfolio(LocalDate date, Map<Stock, Integer> weights);

  /**
   * Saves this portfolio as a readable text file in a unique format to be retrieved and used
   * later.
   *
   * @param path the directory at which to save this file
   * @param name the name of the portfolio
   */
  public void savePortfolio(String path, String name);

  /**
   * Builds a bar chart representing this portfolio's value over time.
   *
   * @param name represents the name of the portfolio.
   * @param start represents the date that should start the bar graph.
   * @param end represents the date that should end the bar graph.
   */
  public String buildBarGraph(String name, LocalDate start, LocalDate end);
}
