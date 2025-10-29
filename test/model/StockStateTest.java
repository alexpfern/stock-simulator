package model;

import model.StockState;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * A class for testing the methods of the StockState class.
 */
public class StockStateTest {
  private StockState stockState;

  @Before
  public void setUp() {
    stockState = new StockState(40.0, 70.0, 30.0, 50.0);
  }

  @Test
  public void testGetOpenPrice() {
    assertEquals(40.0, stockState.getOpenPrice(), .001);
  }

  @Test
  public void testGetHighPrice() {
    assertEquals(70.0, stockState.getHighPrice(), .001);
  }

  @Test
  public void testGetLowPrice() {
    assertEquals(30.0, stockState.getLowPrice(), .001);
  }

  @Test
  public void testGetClosePrice() {
    assertEquals(50.0, stockState.getClosePrice(), .001);
  }
}