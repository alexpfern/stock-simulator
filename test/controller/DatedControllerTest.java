package controller;


import model.DatedStockModel;
import model.DatedStockModelImpl;
import org.junit.Before;
import org.junit.Test;
import view.StockView;
import view.StockViewImpl;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.StringReader;
import java.io.StringWriter;

import static org.junit.Assert.assertEquals;

/**
 * Helps test the DatedController class.
 */
public class DatedControllerTest {

  DatedStockModel mod;
  StringReader read;
  StockView view;
  StringBuilder out;
  DatedControllerImpl amy;


  @Before
  public void setUp() throws Exception {
    mod = new DatedStockModelImpl();
  }

  private String[] getController(String input) {
    StringWriter r = new StringWriter();
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    amy = new DatedControllerImpl(
            mod, new StockViewImpl(new PrintStream(out)), new StringReader("1 amy " + input));
    amy.run();

    String[] output = out.toString().split(System.lineSeparator());
    String[] newArray = new String[output.length - 32];
    System.arraycopy(output, 32, newArray, 0, output.length - 32);

    return newArray;
  }

  @Test
  public void testZeroWelcomeEndMessage() {

    StringWriter r = new StringWriter();
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    amy = new DatedControllerImpl(
            mod, new StockViewImpl(new PrintStream(out)), new StringReader("0\n"));
    amy.run();

    String[] output = out.toString().split(System.lineSeparator());
    assertEquals("Here are the available options.  "
            + "Please write the number associated with the action " +
            "you would like to perform, or 0 to quit: ", output[1]);
    assertEquals("1. Create a portfolio with the given name.", output[2]);
    assertEquals("2. Purchase stocks for a portfolio on a date.", output[3]);
    assertEquals("3. Sell stocks from a portfolio on a date.", output[4]);
    assertEquals("4. Get the value of the given portfolio on the given date.", output[5]);
    assertEquals("5. Rebalance the portfolio on the given date to the desired weights.",
            output[6]);
    assertEquals("6. Get the composition of a portfolio on a certain date.", output[7]);
    assertEquals("7. Get the distribution of value of a portfolio on a specific date.", output[8]);
    assertEquals("8. Get the performance of the graph over time as a bar chart.", output[9]);
    assertEquals("9. Persist a portfolio to memory so that it may live in the files.", output[10]);
    assertEquals("10. Load a portfolio from a given absolute file path.", output[11]);
    assertEquals("11. Check stock's gain/loss over a period of time.", output[12]);
    assertEquals("12. Find the dates which had x-day crossovers in a certain period of time.",
            output[13]);
    assertEquals("13. Check stock's x-day moving average on a given date.", output[14]);
    assertEquals("Goodbye! We hope you enjoyed our stock simulator.", output[15]);
  }

  @Test
  public void testDatedDistributionOfPortfolioValue() {
    String[] output = this.getController("2 2016-02-01 amy AAPL 30 0");

    assertEquals("Please enter the specified date for consideration in this format (YYYY-MM-DD): ",
            output[0]);
    assertEquals("Please enter the portfolio name: ",
            output[1]);
    assertEquals("Please enter the stock ticker name: ", output[2]);
    assertEquals("Please enter the number of shares: ", output[3]);
    assertEquals("Successfully purchased 30 shares of AAPL on 2016-02-01 for amy", output[4]);
  }

  @Test
  public void testPerformanceGraphOverTime() {
    String[] output = this.getController("2 2016-02-01 amy AAPL 30 " +
            "8 amy 2016-02-01 2016-03-01 0");

    assertEquals("Please enter the portfolio name: ", output[20]);
    assertEquals("Please enter the start date for consideration " +
            "in this format (YYYY-MM-DD): ", output[21]);

    assertEquals("Performance of portfolio amy from 2016-02-01 to 2016-03-01", output[23]);

    assertEquals("02/01: *****************************", output[24]);
    assertEquals("02/02: *****************************", output[25]);
    assertEquals("02/03: *****************************", output[26]);
    assertEquals("02/04: *****************************", output[27]);
    assertEquals("02/05: *****************************", output[28]);
    assertEquals("02/06: *****************************", output[29]);
    assertEquals("02/07: *****************************", output[30]);
    assertEquals("02/08: *****************************", output[31]);
    assertEquals("02/09: *****************************", output[32]);
    assertEquals("02/10: *****************************", output[33]);
    assertEquals("02/11: *****************************", output[34]);
    assertEquals("02/12: *****************************", output[35]);
    assertEquals("02/13: *****************************", output[36]);
    assertEquals("02/14: *****************************", output[37]);
    assertEquals("02/15: *****************************", output[38]);
    assertEquals("02/16: *****************************", output[39]);
    assertEquals("02/17: ******************************", output[40]);
    assertEquals("02/18: *****************************", output[41]);
    assertEquals("02/19: *****************************", output[42]);
    assertEquals("02/20: *****************************", output[43]);
    assertEquals("02/21: *****************************", output[44]);
    assertEquals("02/22: ******************************", output[45]);
    assertEquals("02/23: *****************************", output[46]);
    assertEquals("02/24: *****************************", output[47]);
    assertEquals("02/25: ******************************", output[48]);
    assertEquals("02/26: ******************************", output[49]);
    assertEquals("02/27: ******************************", output[50]);
    assertEquals("02/28: ******************************", output[51]);
    assertEquals("02/29: ******************************", output[52]);
    assertEquals("03/01: *******************************", output[53]);

  }

  @Test
  public void testPortfolioCompOnDate() {
    String[] output = this.getController("2 2016-02-01 amy AAPL 30 " +
            "2 2016-02-02 amy NVDA 20 " +
            "6 2016-05-01 amy 0");
    assertEquals("Please enter the specified date for consideration in this format " +
            "(YYYY-MM-DD): ", output[40]);
    assertEquals("Please enter the portfolio name: ", output[41]);
    assertEquals("NVDA: 20.0", output[43]);
    assertEquals("AAPL: 30.0", output[44]);
  }

  @Test
  public void testPurchaseSharesOnDate() {
    String[] output = this.getController("2 2016-02-01 amy AAPL 30 " +
            "2 2016-02-02 amy NVDA 20 0 ");
    assertEquals("Please enter the specified date for consideration in this format (YYYY-MM-DD): ",
            output[0]);
    assertEquals("Please enter the portfolio name: ",
            output[1]);
    assertEquals("Please enter the stock ticker name: ",
            output[2]);
    assertEquals("Please enter the number of shares: ",
            output[3]);
    assertEquals("Successfully purchased 30 shares of AAPL on 2016-02-01 for amy",
            output[4]);

  }

  @Test
  public void testSellSharesOnDate() {
    String[] output = this.getController("2 2016-02-01 amy AAPL 30 " +
            "3 2016-02-02 amy AAPL 30 0");
    assertEquals("Please enter the specified date for consideration in this format (YYYY-MM-DD): ",
            output[20]);
    assertEquals("Please enter the portfolio name: ",
            output[21]);
    assertEquals("Please enter the stock ticker name: ",
            output[22]);
    assertEquals("Please enter the number of shares: ",
            output[23]);
    assertEquals("Successfully sold 30 shares of AAPL on 2016-02-02 for amy",
            output[24]);
  }


  @Test
  public void testValueOfSharesOnDate() {
    String[] output = this.getController("2 2016-02-01 amy AAPL 20 2 2016-02-01 amy" +
            " NFLX 30 7 2016-12-15 amy 0");

    assertEquals("Please enter the specified date for consideration in this format " +
            "(YYYY-MM-DD): ", output[40]);
    assertEquals("Please enter the portfolio name: ", output[41]);
    assertEquals("NFLX: 3750.0", output[43]);
    assertEquals("AAPL: 2316.3999999999996", output[44]);
  }

  @Test
  public void testTotalPortfolioValue() {
    String[] output = this.getController("2 2016-02-01 amy AAPL 20 2 2016-02-01 amy " +
            "NFLX 30 4 amy 2016-12-15 0");
    assertEquals("Please enter the portfolio name: ", output[40]);
    assertEquals("Please enter the desired date for consideration in this format (YYYY-MM-DD): ",
            output[41]);
    assertEquals("Value of portfolio amy on 2016-12-15 was 6066.40", output[42]);
  }
}
