package model;

import model.SimpleStockModel;
import model.SimpleStockModelImpl;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

/**
 * A class for testing the methods of the StockModel interface as implemented by the
 * SimpleStockModelImpl class.
 */
public class SimpleStockModelTest {
  private SimpleStockModel stockModel;

  @Before
  public void setUp() {
    stockModel = new SimpleStockModelImpl();
  }

  @Test
  public void testXDayMovingAverage() {
    assertEquals(176.962, stockModel.movingAverage("GOOG",
            LocalDate.parse("2024-05-29"), 5), 0.001);
    assertEquals(169.477, stockModel.movingAverage("GOOG",
            LocalDate.parse("2024-05-29"), 30), 0.001);
    assertEquals(533.501, stockModel.movingAverage("GOOG",
            LocalDate.parse("2014-05-14"), 30), 0.001);
    assertEquals(561.916, stockModel.movingAverage("GOOG",
            LocalDate.parse("2014-04-02"), 5), 0.001);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testMovingAverageXDayExceeds() {
    stockModel.movingAverage("GOOG", LocalDate.parse("2014-04-01"), 5);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testMovingAverageXDayNegative() {
    stockModel.movingAverage("GOOG", LocalDate.parse("2014-04-01"), -5);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testMovingAverageInvalidTicker() {
    stockModel.movingAverage("AAB", LocalDate.parse("2014-04-01"), 5);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testMovingAverageInvalidDate() {
    stockModel.movingAverage("GOOG", LocalDate.parse("2014-04-12"), 5);
  }

  @Test
  public void testChangeOverTime() {
    assertEquals(3.52, stockModel.changeOverTime("GOOG", LocalDate.parse("2024-05-15"),
            LocalDate.parse("2024-05-29")), .001);
    assertEquals(-9.05, stockModel.changeOverTime("GOOG", LocalDate.parse("2024-04-26"),
            LocalDate.parse("2024-04-30")), .001);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testChangeOverTimeSwappedDates() {
    assertEquals(3.52, stockModel.changeOverTime("GOOG", LocalDate.parse("2024-05-29"),
            LocalDate.parse("2024-05-15")), .001);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testChangeOverTimeInvalidTicker() {
    assertEquals(3.52, stockModel.changeOverTime("AAB", LocalDate.parse("2024-05-15"),
            LocalDate.parse("2024-05-29")), .001);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testChangeOverTimeInvalidStartDate() {
    assertEquals(3.52, stockModel.changeOverTime("GOOG", LocalDate.parse("2024-05-12"),
            LocalDate.parse("2024-05-29")), .001);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testChangeOverTimeInvalidEndDate() {
    assertEquals(3.52, stockModel.changeOverTime("GOOG", LocalDate.parse("2024-05-15"),
            LocalDate.parse("2024-05-26")), .001);
  }

  @Test
  public void testCrossovers() {
    List<LocalDate> expected = new ArrayList<LocalDate>();
    expected.add(LocalDate.parse("2024-01-29"));
    expected.add(LocalDate.parse("2024-01-30"));
    expected.add(LocalDate.parse("2024-02-05"));
    assertEquals(expected, stockModel.crossovers("GOOG", LocalDate.parse("2024-01-29"),
            LocalDate.parse("2024-02-05"), 30));
    assertEquals(new ArrayList<LocalDate>(), stockModel.crossovers("GOOG",
            LocalDate.parse("2023-12-01"), LocalDate.parse("2023-12-06"), 30));
  }

  @Test(expected = IllegalArgumentException.class)
  public void testCrossoversNegativeX() {
    stockModel.crossovers("GOOG", LocalDate.parse("2024-01-29"),
            LocalDate.parse("2024-02-05"), -30);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testCrossoversSwappedDates() {
    stockModel.crossovers("GOOG", LocalDate.parse("2024-02-05"),
            LocalDate.parse("2024-01-29"), 30);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testCrossoversNonexistentStock() {
    stockModel.crossovers("AAB", LocalDate.parse("2024-01-29"),
            LocalDate.parse("2024-02-05"), 30);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testCrossoversInvalidStartDate() {
    stockModel.crossovers("GOOG", LocalDate.parse("2024-01-28"),
            LocalDate.parse("2024-02-05"), 30);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testCrossoversInvalidEndDate() {
    stockModel.crossovers("GOOG", LocalDate.parse("2024-01-29"),
            LocalDate.parse("2024-02-04"), 30);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testCrossoversXExceeds() {
    stockModel.crossovers("GOOG", LocalDate.parse("2014-05-05"),
            LocalDate.parse("2014-05-15"), 30);
  }

  @Test
  public void testPortfolio() {
    stockModel.createPortfolio("port1");
    stockModel.addToPortfolio("port1", "GOOG", 4);
    stockModel.addToPortfolio("port1", "AAPL", 3);
    assertEquals(1275.26, stockModel.portfolioValue("port1",
            LocalDate.parse("2024-05-24")), .001);

    stockModel.createPortfolio("port2");
    stockModel.addToPortfolio("port2", "GOOG", 4);
    stockModel.addToPortfolio("port2", "AAPL", 1);
    stockModel.addToPortfolio("port2", "TGT", 2);
    stockModel.addToPortfolio("port2", "AAPL", 2);
    assertEquals(1600.38, stockModel.portfolioValue("port2",
            LocalDate.parse("2024-05-20")), .001);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testCreateDuplicatePortfolio() {
    stockModel.createPortfolio("port1");
    stockModel.createPortfolio("port1");
  }

  @Test(expected = IllegalArgumentException.class)
  public void testAddToNonexistentPortfolio() {
    stockModel.addToPortfolio("port1", "GOOG", 4);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testAddNonexistentStockToPortfolio() {
    stockModel.createPortfolio("port1");
    stockModel.addToPortfolio("port1", "AAB", 4);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testAddNegativeShares() {
    stockModel.createPortfolio("port1");
    stockModel.addToPortfolio("port1", "GOOG", -4);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testValueOfNonexistentPortfolio() {
    stockModel.portfolioValue("port1", LocalDate.parse("2024-05-29"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void testPortfolioValueInvalidDate() {
    stockModel.createPortfolio("port1");
    stockModel.addToPortfolio("port1", "GOOG", 4);
    stockModel.addToPortfolio("port1", "AAPL", 3);

    stockModel.portfolioValue("port1", LocalDate.parse("1999-11-01"));
  }
}