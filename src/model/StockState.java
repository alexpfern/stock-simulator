package model;

/**
 * A class for representing the state of a stock on a given day, with a value for the price of a
 * single share at open, at close, and at the highest and lowest prices of the day.
 */
public class StockState {
  private double openPrice;
  private double closePrice;
  private double highPrice;
  private double lowPrice;

  /**
   * Constructs a StockState object with the given values.
   *
   * @param openPrice the open price
   * @param highPrice the high price
   * @param lowPrice the low price
   * @param closePrice the close price
   */
  protected StockState(double openPrice, double highPrice, double lowPrice, double closePrice) {
    this.openPrice = openPrice;
    this.closePrice = closePrice;
    this.highPrice = highPrice;
    this.lowPrice = lowPrice;
  }

  /**
   * Gets the open price of this StockState.
   *
   * @return the open price
   */
  protected double getOpenPrice() {
    return this.openPrice;
  }

  /**
   * Gets the close price of this StockState.
   *
   * @return the close price
   */
  protected double getClosePrice() {
    return this.closePrice;
  }

  /**
   * Gets the high price of this StockState.
   *
   * @return the high price
   */
  protected double getHighPrice() {
    return this.highPrice;
  }

  /**
   * Gets the low price of this StockState.
   *
   * @return the low price
   */
  protected double getLowPrice() {
    return this.lowPrice;
  }
}

