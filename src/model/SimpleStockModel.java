package model;

/**
 * Represents a simple model of the stock application, which contains the available stocks as well
 * as the simple portfolios created by the user. Thus, adding shares to a portfolio does not require
 * a date on which to add them, and shares are unable to be sold.
 */
public interface SimpleStockModel extends StockModel {
  /**
   * Adds the given amount of shares of the given stock to the designated portfolio.
   *
   * @param name   name of the desired portfolio
   * @param stock  name of the stock being added
   * @param shares amount of shares to add
   */
  public void addToPortfolio(String name, String stock, int shares);
}
