package model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * A class to represent a simple model of the stock application, which contains a map of the
 * previously accessed stocks in the market and a map of the user-created simple portfolios,
 * allowing users to easily request information on a single stock or a portfolio they have created.
 */
public class SimpleStockModelImpl extends AbstractStockModel implements SimpleStockModel {
  private final Map<String, SimplePortfolio> portfolios;

  /**
   * Creates a default SimpleStockModelImpl object.
   */
  public SimpleStockModelImpl() {
    portfolios = new HashMap<String, SimplePortfolio>();
  }

  @Override
  public void createPortfolio(String name) {
    if (portfolios.containsKey(name)) {
      throw new IllegalArgumentException("There is already a portfolio with this name.");
    }
    this.portfolios.put(name, new SimplePortfolioImpl());
  }

  @Override
  public void addToPortfolio(String name, String stock, int shares) {
    if (!portfolios.containsKey(name)) {
      throw new IllegalArgumentException("No portfolio with name " + name + " exists.");
    }
    this.portfolios.get(name).addSharesOf(this.getStock(stock), shares);
  }

  @Override
  public double portfolioValue(String name, LocalDate date) {
    if (!portfolios.containsKey(name)) {
      throw new IllegalArgumentException("No portfolio with name " + name + " exists.");
    }
    return this.portfolios.get(name).getTotalPrice(date);
  }
}
