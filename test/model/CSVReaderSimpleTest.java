package model;

import model.CSVReaderSimple;
import org.junit.Test;

/**
 * A class for testing the methods of the CSVReaderSimple class.
 */
public class CSVReaderSimpleTest {
  @Test(expected = IllegalArgumentException.class)
  public void testToStockException() {
    MarketRetrieval reader = new CSVReaderSimple();
    reader.toStock("AAB");
  }
}