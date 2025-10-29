package controller;

import static org.junit.Assert.assertEquals;
import org.junit.Test;
import org.junit.Before;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.StringReader;

import model.SimpleStockModel;
import model.SimpleStockModelImpl;
import model.SimpleStockModelMock;
import view.StockView;
import view.StockViewImpl;
import view.StockViewMock;

/**
 * A class for testing the methods of the interface Controller as implemented by the class
 * ControllerImpl.
 */
public class ControllerTest {
  private Controller controller;
  private SimpleStockModel mockModel;
  private StockView mockView;
  private StringBuilder mockModelLog;
  private StringBuilder mockViewLog;
  private ByteArrayOutputStream outputStream;
  private StockView stockView;
  private SimpleStockModel stockModel;
  private Readable input;

  @Before
  public void setUp() {
    mockModelLog = new StringBuilder();
    mockModel = new SimpleStockModelMock(mockModelLog);
    mockViewLog = new StringBuilder();
    mockView = new StockViewMock(mockViewLog);
    stockModel = new SimpleStockModelImpl();
    outputStream = new ByteArrayOutputStream();
    stockView = new StockViewImpl(new PrintStream(outputStream));
  }

  @Test
  public void testWelcomeAndGoodbyeMessage() {
    input = new StringReader("0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("Welcome to the Stock Simulator!", outputStream.toString()
            .split(System.lineSeparator())[0]);
    assertEquals("Here are the available options.  Please write the number associated "
            + "with the action you would like to perform, or 0 to quit: ", outputStream.toString()
            .split(System.lineSeparator())[1]);
    assertEquals("1. Check stock's gain/loss over a period of time.",
            outputStream.toString().split(System.lineSeparator())[2]);
    assertEquals("2. Find the dates which had x-day crossovers in a certain period of time.",
            outputStream.toString().split(System.lineSeparator())[3]);
    assertEquals("3. Check stock's x-day moving average on a given date.",
            outputStream.toString().split(System.lineSeparator())[4]);
    assertEquals("4. Get the value of the given portfolio on the given date.",
            outputStream.toString().split(System.lineSeparator())[5]);
    assertEquals("5. Add to an existing portfolio.",
            outputStream.toString().split(System.lineSeparator())[6]);
    assertEquals("6. Create a portfolio with the given name.",
            outputStream.toString().split(System.lineSeparator())[7]);
    assertEquals("Goodbye! We hope you enjoyed our stock simulator.",
            outputStream.toString().split(System.lineSeparator())[8]);
  }

  @Test
  public void testChangeOverTimeController() {
    input = new StringReader("1 GOOG 2024-05-15 2024-05-29 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("Please enter the stock ticker name: ",
            outputStream.toString().split(System.lineSeparator())[8]);
    assertEquals("Please enter the start date for consideration in this format "
                    + "(YYYY-MM-DD): ",
            outputStream.toString().split(System.lineSeparator())[9]);
    assertEquals("Please enter the end date for consideration in this format "
                    + "(YYYY-MM-DD): ",
            outputStream.toString().split(System.lineSeparator())[10]);
    assertEquals("GOOG saw a change of 3.52 from 2024-05-15 to 2024-05-29",
            outputStream.toString().split(System.lineSeparator())[11]);
    assertEquals("",
            outputStream.toString().split(System.lineSeparator())[12]);
    assertEquals("Goodbye! We hope you enjoyed our stock simulator.",
            outputStream.toString().split(System.lineSeparator())[20]);
  }

  @Test
  public void testXDayCrossoverController() {
    input = new StringReader("2 GOOG 2024-01-29 2024-02-05 30 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("Please enter the stock ticker name: ",
            outputStream.toString().split(System.lineSeparator())[8]);
    assertEquals("Please enter the start date for consideration in this format "
                    + "(YYYY-MM-DD): ",
            outputStream.toString().split(System.lineSeparator())[9]);
    assertEquals("Please enter the end date for consideration in this format "
                    + "(YYYY-MM-DD): ",
            outputStream.toString().split(System.lineSeparator())[10]);
    assertEquals("Please enter the number of days: ",
            outputStream.toString().split(System.lineSeparator())[11]);
    assertEquals("In the given period, GOOG had 30-day crosssovers on the following " +
                    "dates: [2024-01-29, 2024-01-30, 2024-02-05]",
            outputStream.toString().split(System.lineSeparator())[12]);
    assertEquals("",
            outputStream.toString().split(System.lineSeparator())[13]);
    assertEquals("Goodbye! We hope you enjoyed our stock simulator.",
            outputStream.toString().split(System.lineSeparator())[21]);
  }

  @Test
  public void testXDayMovingAverageController() {
    input = new StringReader("3 GOOG 2024-05-29 5 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("Please enter the stock ticker name: ",
            outputStream.toString().split(System.lineSeparator())[8]);
    assertEquals("Please enter the desired date for consideration in this format "
                    + "(YYYY-MM-DD): ",
            outputStream.toString().split(System.lineSeparator())[9]);
    assertEquals("Please enter the number of days: ",
            outputStream.toString().split(System.lineSeparator())[10]);
    assertEquals("The 5-day moving average for GOOG on 2024-05-29 was 176.96",
            outputStream.toString().split(System.lineSeparator())[11]);
    assertEquals("",
            outputStream.toString().split(System.lineSeparator())[12]);
    assertEquals("Goodbye! We hope you enjoyed our stock simulator.",
            outputStream.toString().split(System.lineSeparator())[20]);
  }

  @Test
  public void testPortfolioController() {
    input = new StringReader("6 port 5 port GOOG 2 4 port 2024-05-29 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("Please enter the portfolio name: ",
            outputStream.toString().split(System.lineSeparator())[8]);
    assertEquals("Created a portfolio port",
            outputStream.toString().split(System.lineSeparator())[9]);
    assertEquals("Please enter the portfolio name: ",
            outputStream.toString().split(System.lineSeparator())[18]);
    assertEquals("Please enter the stock ticker name: ",
            outputStream.toString().split(System.lineSeparator())[19]);
    assertEquals("Please enter the number of shares: ",
            outputStream.toString().split(System.lineSeparator())[20]);
    assertEquals("Added 2 shares of GOOG to portfolio port",
            outputStream.toString().split(System.lineSeparator())[21]);
    assertEquals("Please enter the portfolio name: ",
            outputStream.toString().split(System.lineSeparator())[30]);
    assertEquals("Please enter the desired date for consideration in this format "
                    + "(YYYY-MM-DD): ",
            outputStream.toString().split(System.lineSeparator())[31]);
    assertEquals("Value of portfolio port on 2024-05-29 was 354.80",
            outputStream.toString().split(System.lineSeparator())[32]);
    assertEquals("Goodbye! We hope you enjoyed our stock simulator.",
            outputStream.toString().split(System.lineSeparator())[41]);
  }

  @Test
  public void testChangeOverTimeInvalidTicker() {
    input = new StringReader("1 AAB 2024-05-15 2024-05-29 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("No price data found for ticker AAB",
            outputStream.toString().split(System.lineSeparator())[11]);
  }

  @Test
  public void testChangeOverTimeNoDataForStartDate() {
    input = new StringReader("1 GOOG 2024-05-12 2024-05-29 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("GOOG was not open on 2024-05-12",
            outputStream.toString().split(System.lineSeparator())[11]);
  }

  @Test
  public void testChangeOverTimeNoDataForEndDate() {
    input = new StringReader("1 GOOG 2024-05-15 2024-06-01 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("GOOG was not open on 2024-06-01",
            outputStream.toString().split(System.lineSeparator())[11]);
  }

  @Test
  public void testChangeOverTimeEndDateBeforeStartDate() {
    input = new StringReader("1 GOOG 2024-05-29 2024-05-15 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("The start date cannot be after the end date.",
            outputStream.toString().split(System.lineSeparator())[11]);
  }

  @Test
  public void testXDayMovingAverageXExceeds() {
    input = new StringReader("3 GOOG 2014-04-01 5 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("X-day value exceeds existing stock data",
            outputStream.toString().split(System.lineSeparator())[11]);
  }

  @Test
  public void testXDayMovingAverageNegativeX() {
    input = new StringReader("3 GOOG 2014-04-01 -5 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("X must be a positive value",
            outputStream.toString().split(System.lineSeparator())[11]);
  }

  @Test
  public void testXDayMovingAverageInvalidTicker() {
    input = new StringReader("3 AAB 2014-04-01 5 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("No price data found for ticker AAB",
            outputStream.toString().split(System.lineSeparator())[11]);
  }

  @Test
  public void testXDayMovingAverageInvalidDate() {
    input = new StringReader("3 GOOG 2024-06-01 5 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("GOOG was not open on 2024-06-01",
            outputStream.toString().split(System.lineSeparator())[11]);
  }

  @Test
  public void testCrossoversNegativeX() {
    input = new StringReader("2 GOOG 2024-01-29 2024-02-05 -30 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("X must be a positive value",
            outputStream.toString().split(System.lineSeparator())[12]);
  }

  @Test
  public void testCrossoversSwappedDates() {
    input = new StringReader("2 GOOG 2024-02-05 2024-01-29 30 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("The start date cannot be after the end date.",
            outputStream.toString().split(System.lineSeparator())[12]);
  }

  @Test
  public void testCrossoversInvalidTicker() {
    input = new StringReader("2 AAB 2024-01-29 2024-02-05 30 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("No price data found for ticker AAB",
            outputStream.toString().split(System.lineSeparator())[12]);
  }

  @Test
  public void testCrossoversInvalidStartDate() {
    input = new StringReader("2 GOOG 2024-01-28 2024-02-05 30 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("GOOG was not open on 2024-01-28",
            outputStream.toString().split(System.lineSeparator())[12]);
  }

  @Test
  public void testCrossoversInvalidEndDate() {
    input = new StringReader("2 GOOG 2024-01-29 2024-02-04 30 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("GOOG was not open on 2024-02-04",
            outputStream.toString().split(System.lineSeparator())[12]);
  }

  @Test
  public void testCrossoversXExceeds() {
    input = new StringReader("2 GOOG 2014-05-05 2024-05-15 30 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("X-day value exceeds existing stock data",
            outputStream.toString().split(System.lineSeparator())[12]);
  }

  @Test
  public void testCreatePortfolioDuplicate() {
    input = new StringReader("6 port 6 port 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("There is already a portfolio with this name.",
            outputStream.toString().split(System.lineSeparator())[19]);
  }

  @Test
  public void testAddToNonexistentPortfolio() {
    input = new StringReader("5 port GOOG 3 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("No portfolio with name port exists.",
            outputStream.toString().split(System.lineSeparator())[11]);
  }

  @Test
  public void testAddToPortfolioInvalidTicker() {
    input = new StringReader("6 port 5 port AAB 3 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("No price data found for ticker AAB",
            outputStream.toString().split(System.lineSeparator())[21]);
  }

  @Test
  public void testAddToPortfolioNegativeShares() {
    input = new StringReader("6 port 5 port GOOG -3 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("Must add a positive number of shares",
            outputStream.toString().split(System.lineSeparator())[21]);
  }

  @Test
  public void testValueOfNonexistentPortfolio() {
    input = new StringReader("4 port 2024-05-29 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("No portfolio with name port exists.",
            outputStream.toString().split(System.lineSeparator())[10]);
  }

  @Test
  public void testValueOfPortfolioInvalidDate() {
    input = new StringReader("6 port 5 port GOOG 3 4 port 1999-05-29 0");
    controller = new ControllerImpl(stockModel, stockView, input);
    controller.run();
    assertEquals("Invalid date for this portfolio",
            outputStream.toString().split(System.lineSeparator())[32]);
  }

  @Test
  public void testModelMockWithChangeOverTime() {
    input = new StringReader("1 GOOG 2024-05-15 2024-05-29 0");
    controller = new ControllerImpl(mockModel, stockView, input);
    controller.run();
    assertEquals("Stock name: GOOG, start: 2024-05-15, end: 2024-05-29",
            mockModelLog.toString());
  }

  @Test
  public void testModelMockWithXDayMovingAverage() {
    input = new StringReader("3 GOOG 2024-05-15 30 0");
    controller = new ControllerImpl(mockModel, stockView, input);
    controller.run();
    assertEquals("Stock name: GOOG, date: 2024-05-15, x: 30",
            mockModelLog.toString());
  }

  @Test
  public void testModelMockWithXDayCrossover() {
    input = new StringReader("2 GOOG 2024-05-15 2024-05-29 30 0");
    controller = new ControllerImpl(mockModel, stockView, input);
    controller.run();
    assertEquals("Stock name: GOOG, start: 2024-05-15, end: 2024-05-29, x: 30",
            mockModelLog.toString());
  }

  @Test
  public void testModelMockWithCreatePortfolio() {
    input = new StringReader("6 port 0");
    controller = new ControllerImpl(mockModel, stockView, input);
    controller.run();
    assertEquals("Portfolio name: port",
            mockModelLog.toString());
  }

  @Test
  public void testModelMockWithAddToPortfolio() {
    input = new StringReader("5 port GOOG 2 0");
    controller = new ControllerImpl(mockModel, stockView, input);
    controller.run();
    assertEquals("Portfolio name: port, stock name: GOOG, shares: 2",
            mockModelLog.toString());
  }

  @Test
  public void testModelMockWithPortfolioValue() {
    input = new StringReader("4 port 2024-05-29 0");
    controller = new ControllerImpl(mockModel, stockView, input);
    controller.run();
    assertEquals("Portfolio name: port, date: 2024-05-29",
            mockModelLog.toString());
  }

  @Test
  public void testViewMockWithWelcomeMessage() {
    input = new StringReader("0");
    controller = new ControllerImpl(stockModel, mockView, input);
    controller.run();
    assertEquals("Welcome to the Stock Simulator!", mockViewLog.toString()
            .split(System.lineSeparator())[0]);
    assertEquals("Here are the available options.  Please write the number associated "
            + "with the action you would like to perform, or 0 to quit: ", mockViewLog.toString()
            .split(System.lineSeparator())[1]);
    assertEquals("1. Check stock's gain/loss over a period of time.",
            mockViewLog.toString().split(System.lineSeparator())[2]);
    assertEquals("2. Find the dates which had x-day crossovers in a certain period of time.",
            mockViewLog.toString().split(System.lineSeparator())[3]);
    assertEquals("3. Check stock's x-day moving average on a given date.",
            mockViewLog.toString().split(System.lineSeparator())[4]);
    assertEquals("4. Get the value of the given portfolio on the given date.",
            mockViewLog.toString().split(System.lineSeparator())[5]);
    assertEquals("5. Add to an existing portfolio.",
            mockViewLog.toString().split(System.lineSeparator())[6]);
    assertEquals("6. Create a portfolio with the given name.",
            mockViewLog.toString().split(System.lineSeparator())[7]);
    assertEquals("Goodbye! We hope you enjoyed our stock simulator.",
            mockViewLog.toString().split(System.lineSeparator())[8]);
  }

  @Test
  public void testViewMockWithChangeOverTime() {
    input = new StringReader("1 GOOG 2024-05-15 2024-05-29 0");
    controller = new ControllerImpl(stockModel, mockView, input);
    controller.run();
    assertEquals("Please enter the stock ticker name: ",
            mockViewLog.toString().split(System.lineSeparator())[8]);
    assertEquals("Please enter the start date for consideration in this format "
                    + "(YYYY-MM-DD): ",
            mockViewLog.toString().split(System.lineSeparator())[9]);
    assertEquals("Please enter the end date for consideration in this format "
                    + "(YYYY-MM-DD): ",
            mockViewLog.toString().split(System.lineSeparator())[10]);
    assertEquals("GOOG saw a change of 3.52 from 2024-05-15 to 2024-05-29",
            mockViewLog.toString().split(System.lineSeparator())[11]);
    assertEquals("",
            mockViewLog.toString().split(System.lineSeparator())[12]);
    assertEquals("Goodbye! We hope you enjoyed our stock simulator.",
            mockViewLog.toString().split(System.lineSeparator())[20]);
  }

  @Test
  public void testViewMockWithXDayCrossover() {
    input = new StringReader("2 GOOG 2024-01-29 2024-02-05 30 0");
    controller = new ControllerImpl(stockModel, mockView, input);
    controller.run();
    assertEquals("Please enter the stock ticker name: ",
            mockViewLog.toString().split(System.lineSeparator())[8]);
    assertEquals("Please enter the start date for consideration in this format "
                    + "(YYYY-MM-DD): ",
            mockViewLog.toString().split(System.lineSeparator())[9]);
    assertEquals("Please enter the end date for consideration in this format "
                    + "(YYYY-MM-DD): ",
            mockViewLog.toString().split(System.lineSeparator())[10]);
    assertEquals("Please enter the number of days: ",
            mockViewLog.toString().split(System.lineSeparator())[11]);
    assertEquals("In the given period, GOOG had 30-day crosssovers on the following " +
                    "dates: [2024-01-29, 2024-01-30, 2024-02-05]",
            mockViewLog.toString().split(System.lineSeparator())[12]);
    assertEquals("",
            mockViewLog.toString().split(System.lineSeparator())[13]);
    assertEquals("Goodbye! We hope you enjoyed our stock simulator.",
            mockViewLog.toString().split(System.lineSeparator())[21]);
  }

  @Test
  public void testViewMockWithXDayMovingAverage() {
    input = new StringReader("3 GOOG 2024-05-29 5 0");
    controller = new ControllerImpl(stockModel, mockView, input);
    controller.run();
    assertEquals("Please enter the stock ticker name: ",
            mockViewLog.toString().split(System.lineSeparator())[8]);
    assertEquals("Please enter the desired date for consideration in this format "
                    + "(YYYY-MM-DD): ",
            mockViewLog.toString().split(System.lineSeparator())[9]);
    assertEquals("Please enter the number of days: ",
            mockViewLog.toString().split(System.lineSeparator())[10]);
    assertEquals("The 5-day moving average for GOOG on 2024-05-29 was 176.96",
            mockViewLog.toString().split(System.lineSeparator())[11]);
    assertEquals("",
            mockViewLog.toString().split(System.lineSeparator())[12]);
    assertEquals("Goodbye! We hope you enjoyed our stock simulator.",
            mockViewLog.toString().split(System.lineSeparator())[20]);
  }

  @Test
  public void testViewMockWithPortfolio() {
    input = new StringReader("6 port 5 port GOOG 2 4 port 2024-05-29 0");
    controller = new ControllerImpl(stockModel, mockView, input);
    controller.run();
    assertEquals("Please enter the portfolio name: ",
            mockViewLog.toString().split(System.lineSeparator())[8]);
    assertEquals("Created a portfolio port",
            mockViewLog.toString().split(System.lineSeparator())[9]);
    assertEquals("Please enter the portfolio name: ",
            mockViewLog.toString().split(System.lineSeparator())[18]);
    assertEquals("Please enter the stock ticker name: ",
            mockViewLog.toString().split(System.lineSeparator())[19]);
    assertEquals("Please enter the number of shares: ",
            mockViewLog.toString().split(System.lineSeparator())[20]);
    assertEquals("Added 2 shares of GOOG to portfolio port",
            mockViewLog.toString().split(System.lineSeparator())[21]);
    assertEquals("Please enter the portfolio name: ",
            mockViewLog.toString().split(System.lineSeparator())[30]);
    assertEquals("Please enter the desired date for consideration in this format "
                    + "(YYYY-MM-DD): ",
            mockViewLog.toString().split(System.lineSeparator())[31]);
    assertEquals("Value of portfolio port on 2024-05-29 was 354.80",
            mockViewLog.toString().split(System.lineSeparator())[32]);
    assertEquals("Goodbye! We hope you enjoyed our stock simulator.",
            mockViewLog.toString().split(System.lineSeparator())[41]);
  }
}