package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * A mock class of the simple stock model interface for testing interactions with the controller.
 */
public class SimpleStockModelMock implements SimpleStockModel {
  private final StringBuilder log;

  /**
   * Creates a stock model mock containing the given log.
   *
   * @param log a log for storing what is passed to the mock
   */
  public SimpleStockModelMock(StringBuilder log) {
    this.log = Objects.requireNonNull(log);
  }

  @Override
  public void createPortfolio(String name) {
    log.append("Portfolio name: ");
    log.append(name);
  }

  @Override
  public List<LocalDate> crossovers(String stock, LocalDate start, LocalDate end, int x) {
    log.append(String.format("Stock name: %s, start: %s, end: %s, x: %d", stock, start, end, x));
    return new ArrayList<LocalDate>();
  }

  @Override
  public void addToPortfolio(String name, String stock, int shares) {
    log.append(String.format("Portfolio name: %s, stock name: %s, shares: %d", name, stock,
            shares));
  }

  @Override
  public double changeOverTime(String stock, LocalDate start, LocalDate end) {
    log.append(String.format("Stock name: %s, start: %s, end: %s", stock, start, end));
    return 0.0;
  }

  @Override
  public double movingAverage(String stock, LocalDate date, int x) {
    log.append(String.format("Stock name: %s, date: %s, x: %d", stock, date, x));
    return 0.0;
  }

  @Override
  public double portfolioValue(String name, LocalDate date) {
    log.append(String.format("Portfolio name: %s, date: %s", name, date));
    return 0.0;
  }
}
