package model;

import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertEquals;

/**
 * A class for testing the DatedPortfolio interface as implemented by DatedPortfolioImpl.
 */
public class DatedPortfolioTest {
  private DatedPortfolio port;
  private final Stock google = new CSVReaderSimple().toStock("GOOG");
  private final Stock apple = new CSVReaderSimple().toStock("AAPL");
  private final Stock netflix = new CSVReaderSimple().toStock("NFLX");
  private final Stock amazon = new CSVReaderSimple().toStock("AMZN");

  @Before
  public void setUp() {
    port = new DatedPortfolioImpl();
  }

  @Test
  public void testBuyingAndSelling() {
    port.buySharesOf(google, 4, LocalDate.parse("2024-05-17"));
    port.buySharesOf(apple, 1, LocalDate.parse("2024-05-17"));
    port.buySharesOf(apple, 5, LocalDate.parse("2024-05-20"));
    port.sellSharesOf(apple, 3, LocalDate.parse("2024-05-21"));
    assertEquals(899.03, port.getTotalPrice(LocalDate.parse("2024-05-19")),
            .001);
    assertEquals(1860.08, port.getTotalPrice(LocalDate.parse("2024-05-20")),
            .001);
    assertEquals(1295.21, port.getTotalPrice(LocalDate.parse("2024-05-21")),
            .001);

    assertEquals(0.0, port.getTotalPrice(LocalDate.parse("2024-05-12")), .001);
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

    port.buySharesOf(google, 4, LocalDate.parse("2024-05-17"));
    port.buySharesOf(apple, 1, LocalDate.parse("2024-05-17"));
    port.buySharesOf(apple, 5, LocalDate.parse("2024-05-20"));
    port.sellSharesOf(apple, 3, LocalDate.parse("2024-05-21"));

    assertEquals(expected1, port.composition(LocalDate.parse("2024-05-17")));
    assertEquals(expected2, port.composition(LocalDate.parse("2024-05-20")));
    assertEquals(expected3, port.composition(LocalDate.parse("2024-05-21")));
    assertEquals(new HashMap<String, Double>(), port.composition(LocalDate.parse("2024-05-12")));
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

    port.buySharesOf(google, 4, LocalDate.parse("2024-05-17"));
    port.buySharesOf(apple, 1, LocalDate.parse("2024-05-17"));
    port.buySharesOf(apple, 5, LocalDate.parse("2024-05-20"));
    port.sellSharesOf(apple, 3, LocalDate.parse("2024-05-21"));

    assertEquals(expected1, port.valueDistribution(LocalDate.parse("2024-05-19")));
    assertEquals(expected2, port.valueDistribution(LocalDate.parse("2024-05-20")));
    assertEquals(expected3, port.valueDistribution(LocalDate.parse("2024-05-21")));
    assertEquals(new HashMap<String, Double>(),
            port.valueDistribution(LocalDate.parse("2024-05-12")));
  }

  @Test
  public void testRebalance() {
    Map<String, Double> expectedBefore = new HashMap<String, Double>();
    expectedBefore.put("GOOG", 179.54 * 4.0);
    expectedBefore.put("AAPL", 577.0500000000001);
    expectedBefore.put("AMZN", 183.15 * 3);
    expectedBefore.put("NFLX", 650.61 * 2);

    port.buySharesOf(google, 4, LocalDate.parse("2024-05-17"));
    port.buySharesOf(apple, 1, LocalDate.parse("2024-05-17"));
    port.buySharesOf(apple, 5, LocalDate.parse("2024-05-20"));
    port.sellSharesOf(apple, 3, LocalDate.parse("2024-05-21"));
    port.buySharesOf(amazon, 3, LocalDate.parse("2024-05-17"));
    port.buySharesOf(netflix, 2, LocalDate.parse("2024-05-20"));

    assertEquals(expectedBefore, port.valueDistribution(LocalDate.parse("2024-05-21")));

    Map<Stock, Integer> weights = new HashMap<Stock, Integer>();
    weights.put(apple, 30);
    weights.put(google, 40);
    weights.put(amazon, 25);
    weights.put(netflix, 5);

    port.rebalancePortfolio(LocalDate.parse("2024-05-22"), weights);

    Map<String, Double> expectedAfter = new HashMap<String, Double>();
    expectedAfter.put("GOOG", 1246.012);
    expectedAfter.put("AAPL", 934.509);
    expectedAfter.put("AMZN", 778.7575);
    expectedAfter.put("NFLX", 155.7515);

    Map<String, Double> trueValues = port.valueDistribution(LocalDate.parse("2024-05-22"));

    assertEquals(expectedAfter.get("AAPL"), trueValues.get("AAPL"), .001);
    assertEquals(expectedAfter.get("AMZN"), trueValues.get("AMZN"), .001);
    assertEquals(expectedAfter.get("GOOG"), trueValues.get("GOOG"), .001);
    assertEquals(expectedAfter.get("NFLX"), trueValues.get("NFLX"), .001);

    Double expectedTotalPrice = 0.0;
    for (Double value : trueValues.values()) {
      expectedTotalPrice += value;
    }
    assertEquals(expectedTotalPrice, port.getTotalPrice(LocalDate.parse("2024-05-22")), .001);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testRebalanceOnClosedDate() {
    port.buySharesOf(google, 4, LocalDate.parse("2024-05-17"));
    port.buySharesOf(apple, 1, LocalDate.parse("2024-05-17"));
    port.buySharesOf(apple, 5, LocalDate.parse("2024-05-20"));
    port.sellSharesOf(apple, 3, LocalDate.parse("2024-05-21"));
    port.buySharesOf(amazon, 3, LocalDate.parse("2024-05-17"));
    port.buySharesOf(netflix, 2, LocalDate.parse("2024-05-20"));

    Map<Stock, Integer> weights = new HashMap<Stock, Integer>();
    weights.put(apple, 30);
    weights.put(google, 40);
    weights.put(amazon, 25);
    weights.put(netflix, 5);

    port.rebalancePortfolio(LocalDate.parse("2024-05-19"), weights);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testNegativeWeightsRebalance() {
    Map<Stock, Integer> map = new HashMap<Stock, Integer>();
    map.put(apple, 30);
    map.put(google, 20);
    map.put(netflix, 20);
    map.put(amazon, -20);
    port.rebalancePortfolio(LocalDate.parse("2024-05-29"), map);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testInvalidSumRebalance() {
    Map<Stock, Integer> map = new HashMap<Stock, Integer>();
    map.put(apple, 30);
    map.put(google, 20);
    map.put(netflix, 20);
    map.put(amazon, 20);
    port.rebalancePortfolio(LocalDate.parse("2024-05-29"), map);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testBuyingNegative() {
    port.buySharesOf(google, -4, LocalDate.parse("2024-05-17"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void testSellingNegative() {
    port.buySharesOf(google, 4, LocalDate.parse("2024-05-17"));
    port.sellSharesOf(google, -4, LocalDate.parse("2024-05-17"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void buyingOutOfOrder() {
    port.buySharesOf(google, 4, LocalDate.parse("2024-05-20"));
    port.buySharesOf(google, 4, LocalDate.parse("2024-05-17"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void buyingWhenClosed() {
    port.buySharesOf(google, 4, LocalDate.parse("2024-05-19"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void sellingWhenClosed() {
    port.buySharesOf(google, 4, LocalDate.parse("2024-05-17"));
    port.sellSharesOf(google, 4, LocalDate.parse("2024-05-19"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void sellingOutOfOrder() {
    port.buySharesOf(google, 4, LocalDate.parse("2024-05-20"));
    port.sellSharesOf(google, 4, LocalDate.parse("2024-05-17"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void sellingNonexistentShares() {
    port.buySharesOf(google, 4, LocalDate.parse("2024-05-17"));
    port.sellSharesOf(apple, 4, LocalDate.parse("2024-05-20"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void overselling() {
    port.buySharesOf(google, 4, LocalDate.parse("2024-05-17"));
    port.sellSharesOf(google, 6, LocalDate.parse("2024-05-20"));
  }
}