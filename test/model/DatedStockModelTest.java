package model;

import static org.junit.Assert.assertEquals;
import org.junit.Test;
import org.junit.Before;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A class for testing the methods of the DatedStockModel interface as implemented by the
 * DatedStockModelImpl class.
 */
public class DatedStockModelTest {
  private DatedStockModel stockModel;

  @Before
  public void setUp() {
    stockModel = new DatedStockModelImpl();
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
  public void testBuyingAndSelling() {
    stockModel.createPortfolio("port");
    stockModel.buyShares("port", "GOOG", 4, LocalDate.parse("2024-05-17"));
    stockModel.buyShares("port", "AAPL", 1, LocalDate.parse("2024-05-17"));
    stockModel.buyShares("port", "AAPL", 5, LocalDate.parse("2024-05-20"));
    stockModel.sellShares("port", "AAPL", 3, LocalDate.parse("2024-05-21"));
    assertEquals(899.03, stockModel.portfolioValue("port", LocalDate.parse("2024-05-19")),
            .001);
    assertEquals(1860.08, stockModel.portfolioValue("port", LocalDate.parse("2024-05-20")),
            .001);
    assertEquals(1295.21, stockModel.portfolioValue("port", LocalDate.parse("2024-05-21")),
            .001);

    assertEquals(0.0, stockModel.portfolioValue("port", LocalDate.parse("2024-05-12")),
            .001);
  }

  @Test
  public void testLoadPortfolio() {
    stockModel.loadPortfolio("res/port.txt");
    assertEquals(1295.21, stockModel.portfolioValue("port", LocalDate.parse("2024-05-21")),
            .001);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testCreateDuplicatePortfolio() {
    stockModel.createPortfolio("port1");
    stockModel.createPortfolio("port1");
  }

  @Test(expected = IllegalArgumentException.class)
  public void testBuySharesInNonexistentPortfolio() {
    stockModel.buyShares("port1", "GOOG", 4, LocalDate.parse("2024-05-17"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void testBuySharesInvalidDate() {
    stockModel.createPortfolio("port1");
    stockModel.buyShares("port1", "GOOG", 4, LocalDate.parse("2024-05-19"));
  }

  @Test
  public void testComposition() {
    Map<String, Double> expected1 = new HashMap<String, Double>();
    expected1.put("GOOG", 4.0);
    expected1.put("AAPL", 1.0);

    Map<String, Double> expected2 = new HashMap<String, Double>();
    expected2.put("GOOG", 4.0);
    expected2.put("AAPL", 6.0);

    Map<String, Double> expected3 = new HashMap<String, Double>();
    expected3.put("GOOG", 4.0);
    expected3.put("AAPL", 3.0);

    stockModel.createPortfolio("port");

    stockModel.buyShares("port", "GOOG", 4, LocalDate.parse("2024-05-17"));
    stockModel.buyShares("port", "AAPL", 1, LocalDate.parse("2024-05-17"));
    stockModel.buyShares("port", "AAPL", 5, LocalDate.parse("2024-05-20"));
    stockModel.sellShares("port", "AAPL", 3, LocalDate.parse("2024-05-21"));

    assertEquals(expected1, stockModel.portComposition("port", LocalDate.parse("2024-05-19")));
    assertEquals(expected2, stockModel.portComposition("port", LocalDate.parse("2024-05-20")));
    assertEquals(expected3, stockModel.portComposition("port", LocalDate.parse("2024-05-21")));
    assertEquals(new HashMap<String, Double>(),
            stockModel.portComposition("port", LocalDate.parse("2024-05-12")));
  }

  @Test
  public void testDistribution() {
    Map<String, Double> expected1 = new HashMap<String, Double>();
    expected1.put("GOOG", 177.29 * 4.0);
    expected1.put("AAPL", 189.87);

    Map<String, Double> expected2 = new HashMap<String, Double>();
    expected2.put("GOOG", 178.46 * 4.0);
    expected2.put("AAPL", 191.04 * 6.0);

    Map<String, Double> expected3 = new HashMap<String, Double>();
    expected3.put("GOOG", 179.54 * 4.0);
    expected3.put("AAPL", 577.0500000000001);

    stockModel.createPortfolio("port");

    stockModel.buyShares("port", "GOOG", 4, LocalDate.parse("2024-05-17"));
    stockModel.buyShares("port", "AAPL", 1, LocalDate.parse("2024-05-17"));
    stockModel.buyShares("port", "AAPL", 5, LocalDate.parse("2024-05-20"));
    stockModel.sellShares("port", "AAPL", 3, LocalDate.parse("2024-05-21"));

    assertEquals(expected1, stockModel.portValueDistribution("port",
            LocalDate.parse("2024-05-19")));
    assertEquals(expected2, stockModel.portValueDistribution("port",
            LocalDate.parse("2024-05-20")));
    assertEquals(expected3, stockModel.portValueDistribution(
            "port", LocalDate.parse("2024-05-21")));
    assertEquals(new HashMap<String, Double>(),
            stockModel.portValueDistribution("port", LocalDate.parse("2024-05-12")));
  }

  @Test
  public void testRebalance() {
    Map<String, Double> expectedBefore = new HashMap<String, Double>();
    expectedBefore.put("GOOG", 179.54 * 4.0);
    expectedBefore.put("AAPL", 577.0500000000001);
    expectedBefore.put("AMZN", 183.15 * 3);
    expectedBefore.put("NFLX", 650.61 * 2);

    stockModel.createPortfolio("port");
    stockModel.buyShares("port", "GOOG", 4, LocalDate.parse("2024-05-17"));
    stockModel.buyShares("port", "AAPL", 1, LocalDate.parse("2024-05-17"));
    stockModel.buyShares("port", "AAPL", 5, LocalDate.parse("2024-05-20"));
    stockModel.sellShares("port", "AAPL", 3, LocalDate.parse("2024-05-21"));
    stockModel.buyShares("port", "AMZN", 3, LocalDate.parse("2024-05-17"));
    stockModel.buyShares("port", "NFLX", 2, LocalDate.parse("2024-05-20"));

    assertEquals(expectedBefore, stockModel.portValueDistribution("port",
            LocalDate.parse("2024-05-21")));

    Map<String, Integer> weights = new HashMap<String, Integer>();
    weights.put("AAPL", 30);
    weights.put("GOOG", 40);
    weights.put("AMZN", 25);
    weights.put("NFLX", 5);

    stockModel.rebalance("port", LocalDate.parse("2024-05-22"), weights);

    Map<String, Double> expectedAfter = new HashMap<String, Double>();
    expectedAfter.put("GOOG", 1246.012);
    expectedAfter.put("AAPL", 934.509);
    expectedAfter.put("AMZN", 778.7575);
    expectedAfter.put("NFLX", 155.7515);

    Map<String, Double> trueValues = stockModel.portValueDistribution("port",
            LocalDate.parse("2024-05-22"));

    assertEquals(expectedAfter.get("AAPL"), trueValues.get("AAPL"), .001);
    assertEquals(expectedAfter.get("AMZN"), trueValues.get("AMZN"), .001);
    assertEquals(expectedAfter.get("GOOG"), trueValues.get("GOOG"), .001);
    assertEquals(expectedAfter.get("NFLX"), trueValues.get("NFLX"), .001);

    Double expectedTotalPrice = 0.0;
    for (Double value : trueValues.values()) {
      expectedTotalPrice += value;
    }
    assertEquals(expectedTotalPrice, stockModel.portfolioValue("port",
            LocalDate.parse("2024-05-22")), .001);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testRebalanceOnClosedDate() {
    stockModel.createPortfolio("port");

    stockModel.buyShares("port", "GOOG", 4, LocalDate.parse("2024-05-17"));
    stockModel.buyShares("port", "AAPL", 1, LocalDate.parse("2024-05-17"));
    stockModel.buyShares("port", "AAPL", 5, LocalDate.parse("2024-05-20"));
    stockModel.sellShares("port", "AAPL", 3, LocalDate.parse("2024-05-21"));
    stockModel.buyShares("port", "AMZN", 3, LocalDate.parse("2024-05-17"));
    stockModel.buyShares("port", "NFLX", 2, LocalDate.parse("2024-05-20"));

    Map<String, Integer> weights = new HashMap<String, Integer>();
    weights.put("AAPL", 30);
    weights.put("GOOG", 40);
    weights.put("AMZN", 25);
    weights.put("NFLX", 5);

    stockModel.rebalance("port", LocalDate.parse("2024-05-19"), weights);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testNegativeWeightsRebalance() {
    Map<String, Integer> weights = new HashMap<String, Integer>();
    weights.put("AAPL", 30);
    weights.put("GOOG", 40);
    weights.put("AMZN", 25);
    weights.put("NFLX", -5);

    stockModel.createPortfolio("port");
    stockModel.rebalance("port", LocalDate.parse("2024-05-22"), weights);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testInvalidSumRebalance() {
    Map<String, Integer> weights = new HashMap<String, Integer>();
    weights.put("AAPL", 30);
    weights.put("GOOG", 40);
    weights.put("AMZN", 20);
    weights.put("NFLX", 20);

    stockModel.createPortfolio("port");
    stockModel.rebalance("port", LocalDate.parse("2024-05-22"), weights);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testBuyingNegative() {
    stockModel.createPortfolio("port");
    stockModel.buyShares("port", "GOOG", -4, LocalDate.parse("2024-05-17"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void testSellingNegative() {
    stockModel.createPortfolio("port");
    stockModel.buyShares("port", "GOOG", 4, LocalDate.parse("2024-05-17"));
    stockModel.sellShares("port", "GOOG", -4, LocalDate.parse("2024-05-20"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void buyingOutOfOrder() {
    stockModel.createPortfolio("port");
    stockModel.buyShares("port", "GOOG", 4, LocalDate.parse("2024-05-20"));
    stockModel.buyShares("port", "GOOG", 4, LocalDate.parse("2024-05-17"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void buyingWhenClosed() {
    stockModel.createPortfolio("port");
    stockModel.buyShares("port", "GOOG", 4, LocalDate.parse("2024-05-19"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void sellingWhenClosed() {
    stockModel.createPortfolio("port");
    stockModel.buyShares("port", "GOOG", 4, LocalDate.parse("2024-05-17"));
    stockModel.sellShares("port", "GOOG", 4, LocalDate.parse("2024-05-19"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void sellingOutOfOrder() {
    stockModel.createPortfolio("port");
    stockModel.buyShares("port", "GOOG", 4, LocalDate.parse("2024-05-20"));
    stockModel.sellShares("port", "GOOG", 4, LocalDate.parse("2024-05-17"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void sellingNonexistentShares() {
    stockModel.createPortfolio("port");
    stockModel.sellShares("port", "AAPL", 4, LocalDate.parse("2024-05-20"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void overselling() {
    stockModel.createPortfolio("port");
    stockModel.buyShares("port", "GOOG", 4, LocalDate.parse("2024-05-17"));
    stockModel.sellShares("port", "GOOG", 6, LocalDate.parse("2024-05-20"));
  }
}