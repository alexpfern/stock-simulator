package model;

import model.SimplePortfolio;
import model.SimplePortfolioImpl;
import model.CSVReaderSimple;
import model.Stock;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.assertEquals;

/**
 * A class for testing the methods of the SimplePortfolio interface as implemented by the
 * SimplePortfolioImpl class.
 */
public class SimplePortfolioTest {
  private SimplePortfolio port;
  private Stock google;
  private Stock apple;

  @Before
  public void setUp() {
    port = new SimplePortfolioImpl();
    google = new CSVReaderSimple().toStock("GOOG");
    apple = new CSVReaderSimple().toStock("AAPL");
  }

  @Test
  public void testPortfolio() {
    port.addSharesOf(google, 4);
    port.addSharesOf(apple, 1);
    assertEquals(910.51, port.getTotalPrice(LocalDate.parse("2024-05-21")), .001);

    port.addSharesOf(apple, 5);
    assertEquals(1872.26, port.getTotalPrice(LocalDate.parse("2024-05-21")), .001);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testAddNegativeShares() {
    port.addSharesOf(apple, -3);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testGetTotalPriceInvalidDate() {
    port.addSharesOf(google, 4);
    port.addSharesOf(apple, 3);

    port.getTotalPrice(LocalDate.parse("1999-11-01"));
  }
}