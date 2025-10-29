package model;

/**
 * An interface containing the public methods involving retrieving data about the stock market.
 */
public interface MarketRetrieval {
  /**
   * This function reads the CSV data containing stock information returned by the API for the
   * given ticker and constructs the corresponding Stock object.
   *
   * @param stockName represents the name of the stock; i.e., IBM.
   */
  public Stock toStock(String stockName);
}
