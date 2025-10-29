package model;

import model.CSVReaderSimple;
import model.Stock;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

/**
 * A class for testing the methods of the Stock interface as implemented by the SimpleStock
 * class.
 */
public class StockTest {
  private Stock stock;

  @Before
  public void setUp() {
    stock = new CSVReaderSimple().toStock("GOOG");
  }

  @Test
  public void testXDayMovingAverage() {
    assertEquals(176.962, stock.xDayMovingAverage(LocalDate.parse("2024-05-29"),
            5), 0.001);
    assertEquals(169.477, stock.xDayMovingAverage(LocalDate.parse("2024-05-29"),
            30), 0.001);
    assertEquals(533.501, stock.xDayMovingAverage(LocalDate.parse("2014-05-14"),
            30), 0.001);
    assertEquals(561.916, stock.xDayMovingAverage(LocalDate.parse("2014-04-02"),
            5), 0.001);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testMovingAverageXDayExceeds() {
    stock.xDayMovingAverage(LocalDate.parse("2014-04-01"), 5);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testMovingAverageXDayNegative() {
    stock.xDayMovingAverage(LocalDate.parse("2014-04-01"), -5);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testMovingAverageInvalidDate() {
    stock.xDayMovingAverage(LocalDate.parse("2014-04-12"), -5);
  }

  @Test
  public void testGetClosingPrice() {
    assertEquals(170.9, stock.getClosingPrice(LocalDate.parse("2024-05-13")), .001);
    assertEquals(558.46, stock.getClosingPrice(LocalDate.parse("2014-03-27")), .001);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testClosingPriceOnClosedDate() {
    stock.getClosingPrice(LocalDate.parse("2014-04-06"));
  }

  @Test
  public void testCrossovers() {
    List<LocalDate> expected = new ArrayList<LocalDate>();
    expected.add(LocalDate.parse("2024-01-29"));
    expected.add(LocalDate.parse("2024-01-30"));
    expected.add(LocalDate.parse("2024-02-05"));
    assertEquals(expected, stock.xDayCrossovers(LocalDate.parse("2024-01-29"),
            LocalDate.parse("2024-02-05"), 30));
    assertEquals(new ArrayList<LocalDate>(), stock.xDayCrossovers(
            LocalDate.parse("2023-12-01"), LocalDate.parse("2023-12-06"), 30));
  }

  @Test(expected = IllegalArgumentException.class)
  public void testCrossoversNegativeX() {
    stock.xDayCrossovers(LocalDate.parse("2024-01-29"),
            LocalDate.parse("2024-02-05"), -30);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testCrossoversInvalidStartDate() {
    stock.xDayCrossovers(LocalDate.parse("2024-01-28"),
            LocalDate.parse("2024-02-05"), 30);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testCrossoversInvalidEndDate() {
    stock.xDayCrossovers(LocalDate.parse("2024-01-29"),
            LocalDate.parse("2024-02-04"), 30);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testCrossoversXExceeds() {
    stock.xDayCrossovers(LocalDate.parse("2014-05-05"),
            LocalDate.parse("2014-05-15"), 30);
  }
}