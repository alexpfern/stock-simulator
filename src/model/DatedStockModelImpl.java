package model;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * This represents a dated stock model object, allowing for dated portfolios to be created, stored,
 * and altered, and for information about stocks to be accessed. This implementation uses a map
 * of String to DatedPortfolio objects to store portfolios under specified names.
 */
public class DatedStockModelImpl extends AbstractStockModel implements DatedStockModel {
  private Map<String, DatedPortfolio> portfolios;

  /**
   * Creates a new DatedStockModel object with no portfolios.
   */
  public DatedStockModelImpl() {
    super();
    this.portfolios = new HashMap<String, DatedPortfolio>();
  }

  @Override
  public void createPortfolio(String name) {
    if (this.portfolios.containsKey(name)) {
      throw new IllegalArgumentException("There is already a portfolio with this name.");
    }
    else {
      portfolios.put(name, new DatedPortfolioImpl());
    }
  }

  @Override
  public double portfolioValue(String name, LocalDate date) {
    return this.getPortfolio(name).getTotalPrice(date);
  }

  @Override
  public Map<String, Double> portComposition(String name, LocalDate date) {
    return this.getPortfolio(name).composition(date);
  }

  @Override
  public Map<String, Double> portValueDistribution(String name, LocalDate date) {
    return this.getPortfolio(name).valueDistribution(date);
  }

  @Override
  public void buyShares(String name, String stock, int shares, LocalDate date) {
    this.getPortfolio(name).buySharesOf(this.getStock(stock), shares, date);
  }

  @Override
  public void sellShares(String name, String stock, double shares, LocalDate date) {
    this.getPortfolio(name).sellSharesOf(this.getStock(stock), shares, date);
  }

  @Override
  public void rebalance(String name, LocalDate date, Map<String, Integer> weights) {
    Map<Stock, Integer> stockWeights = new HashMap<Stock, Integer>();
    for (Map.Entry<String, Integer> entry : weights.entrySet()) {
      stockWeights.put(this.getStock(entry.getKey()), entry.getValue());
    }
    this.getPortfolio(name).rebalancePortfolio(date, stockWeights);
  }

  @Override
  public void savePortfolio(String name, String path) {
    this.getPortfolio(name).savePortfolio(path, name);
  }

  @Override
  public String loadPortfolio(String path) {
    Scanner sc;
    String name;
    try {
      sc = new Scanner(new File(path));
    }
    catch (FileNotFoundException e) {
      throw new IllegalArgumentException("No file found at this path. Please enter a valid path.");
    }
    try {
      name = sc.next();
      this.createPortfolio(name);
      sc.nextLine();
      sc.nextLine();
      while (!sc.next().equals("}")) {
        String stock = sc.next();
        List<String> transactions = new ArrayList<String>();
        String current = sc.next();
        while (!current.equals(">")) {
          transactions.add(current);
          current = sc.next();
        }
        for (int i = transactions.size() - 1; i >= 0; i--) {
          String[] transaction = transactions.get(i).split(",");
          LocalDate date = LocalDate.parse(transaction[0]);
          Double shares = Double.parseDouble(transaction[1]);
          if (shares < 0) {
            this.sellShares(name, stock, -shares, date);
          }
          else {
            this.buyShares(name, stock, shares.intValue(), date);
          }
        }
        sc.nextLine();
      }
      return name;
    }
    catch (Exception e) {
      throw new IllegalArgumentException("Please provide a file in the correct format");
    }
  }

  private DatedPortfolio getPortfolio(String name) {
    if (!this.portfolios.containsKey(name)) {
      throw new IllegalArgumentException("No portfolio with name " + name + " exists.");
    }
    return this.portfolios.get(name);
  }

  @Override
  public String buildBarChart(String name, LocalDate start, LocalDate end) {
    if (!this.portfolios.containsKey(name)) {
      throw new IllegalArgumentException("No portfolio with name " + name + " exists.");
    }
    return this.getPortfolio(name).buildBarGraph(name, start, end);
  }
}
