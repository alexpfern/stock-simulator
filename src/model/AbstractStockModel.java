package model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * An abstract class that abstracts the common methods of the StockModelImpl and DatedStockModelImpl
 * classes.
 */
abstract class AbstractStockModel implements StockModel {
  private Map<String, Stock> market;

  public AbstractStockModel() {
    market = new HashMap<String, Stock>();
  }

  @Override
  public double changeOverTime(String stock, LocalDate start, LocalDate end) {
    if (start.isAfter(end)) {
      throw new IllegalArgumentException("The start date cannot be after the end date.");
    }
    return this.getStock(stock).getClosingPrice(end) - this.getStock(stock).getClosingPrice(start);
  }

  @Override
  public double movingAverage(String stock, LocalDate date, int x) {
    return this.getStock(stock).xDayMovingAverage(date, x);
  }

  @Override
  public List<LocalDate> crossovers(String stock, LocalDate start, LocalDate end, int x) {
    if (start.isAfter(end)) {
      throw new IllegalArgumentException("The start date cannot be after the end date.");
    }
    return this.getStock(stock).xDayCrossovers(start, end, x);
  }

  @Override
  public abstract void createPortfolio(String name);

  @Override
  public abstract double portfolioValue(String name, LocalDate date);

  protected Stock getStock(String name) {
    if (!market.containsKey(name)) {
      market.put(name, new CSVReaderSimple().toStock(name));
    }
    return market.get(name);
  }
}
