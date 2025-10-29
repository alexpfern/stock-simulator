package model;

/**
 * This represents a simple stock portfolio object, where the shares held within the portfolio are
 * not bought or sold on specific dates but rather exist indefinitely.
 */
public interface SimplePortfolio extends Portfolio {
  /**
   * Adds the given amount of shares of the given stock to this simple portfolio, where date is
   * irrelevant.
   *
   * @param stock  the stock being added to this portfolio
   * @param shares the number of shares of this stock being added
   */
  public void addSharesOf(Stock stock, int shares);
}
