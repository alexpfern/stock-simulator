package view;

import static org.junit.Assert.assertEquals;
import org.junit.Test;
import org.junit.Before;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 * A class for testing the methods of the StockView interface as implemented by StockViewImpl.
 */
public class StockViewTest {
  private ByteArrayOutputStream outputStream;
  private StockView stockView;

  @Before
  public void setUp() {
    outputStream = new ByteArrayOutputStream();
    stockView = new StockViewImpl(new PrintStream(outputStream));
  }

  @Test
  public void testPrintMessage() {
    assertEquals("", outputStream.toString());
    stockView.printMessage("Hello there.");
    assertEquals("Hello there." + System.lineSeparator(), outputStream.toString());
  }
}