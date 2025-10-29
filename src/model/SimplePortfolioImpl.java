package model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * This class represents a simple portfolio object, where stocks are collected with a certain
 * number of shares and their total value can be calculated on any date where all present stocks
 * were open.
 */
public class SimplePortfolioImpl implements SimplePortfolio {
  private final Map<Stock, Integer> inventory;

  /**
   * Constructs an empty portfolio that can hold stocks and their respective number of shares,
   * disregarding a purchase date.
   */
  SimplePortfolioImpl() {
    this.inventory = new HashMap<Stock, Integer>();
  }

  @Override
  public void addSharesOf(Stock stock, int shares) {
    if (shares <= 0) {
      throw new IllegalArgumentException("Must add a positive number of shares");
    }
    if (inventory.containsKey(stock)) {
      inventory.put(stock, inventory.get(stock) + shares);
    } else {
      inventory.put(stock, shares);
    }
  }

  @Override
  public double getTotalPrice(LocalDate dateOfInquiry) {
    double total = 0.0;
    for (Map.Entry<Stock, Integer> entry : inventory.entrySet()) {
      Stock stock = entry.getKey();
      int shares = entry.getValue();
      try {
        total += stock.getClosingPrice(dateOfInquiry) * shares;
      } catch (Exception e) {
        throw new IllegalArgumentException("Invalid date for this portfolio");
      }
    }
    return total;
  }
}
