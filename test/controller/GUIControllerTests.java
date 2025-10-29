package controller;

import model.DatedStockModel;
import model.DatedStockModelImpl;
import org.junit.Before;
import org.junit.Test;
import view.GUIStockView;
import view.GUIStockViewMock;

import static org.junit.Assert.assertEquals;

/**
 * This class helps test the custom-made GUI controller.
 */
public class GUIControllerTests {
  DatedStockModel model;
  GUIStockView view; // need to use class name for getLog() function
  GUIController controller;
  GUIController con;
  StringBuilder log;

  @Before
  public void setUp() {
    this.model = new DatedStockModelImpl();
    log = new StringBuilder();
    this.view = new GUIStockViewMock(log);
    this.controller = new GUIController(model);
    this.controller.setView(view);
    this.con = new GUIController(model);
    this.con.setView(view);
    this.con.createPortfolio("amy");
  }

  private String getLastLine() {
    String[] out = log.toString().split("\n");
    return out[out.length - 1];
  }

  @Test
  public void onePortfolioDoesItAllPartOne() {
    controller.createPortfolio("jane");

    // Buy AAPL
    controller.buyStocks("jane", "AAPL", "24", "04", "04", "2024");
    controller.portfolioComposition("jane", "04", "04", "2024");
    assertEquals("<HTML>The composition of jane on 2024-04-04 was:<BR>AAPL: 24.0<BR></HTML>",
            this.getLastLine());

    // Buy NVDA
    controller.buyStocks("jane", "NVDA", "12", "04", "12", "2024");

    controller.portfolioValue("jane", "04", "13", "2024");
    assertEquals("The value of jane on 2024-04-13 was $14819.52",
            this.getLastLine());

    controller.portfolioComposition("jane", "04", "13", "2024");
    assertEquals("<HTML>The composition of jane on 2024-04-13 was:" +
                    "<BR>NVDA: 12.0<BR>AAPL: 24.0<BR></HTML>",
            this.getLastLine());



    // Buy NFLX
    controller.buyStocks("jane", "NFLX", "2", "04", "18", "2024");

    controller.portfolioValue("jane", "04", "19", "2024");
    assertEquals("The value of jane on 2024-04-19 was $14214.08",
            this.getLastLine());

    controller.portfolioComposition("jane", "04", "19", "2024");
    assertEquals("<HTML>The composition of jane on 2024-04-19 was:" +
                    "<BR>NFLX: 2.0<BR>NVDA: 12.0<BR>AAPL: 24.0<BR></HTML>",
            this.getLastLine());


    controller.savePortfolio("jane", "test/controller/portfolios");
  }

  @Test
  public void onePortfolioDoesItAllPartTwo() {
    controller.loadPortfolio("test/controller/portfolios/jane.txt");

    // 04/19/2024 should yield identical results
    controller.portfolioValue("jane", "04", "19", "2024");
    assertEquals("The value of jane on 2024-04-19 was $14214.08",
            this.getLastLine());

    controller.portfolioComposition("jane", "04", "19", "2024");
    assertEquals("<HTML>The composition of jane on 2024-04-19 was:" +
                    "<BR>NFLX: 2.0<BR>NVDA: 12.0<BR>AAPL: 24.0<BR></HTML>",
            this.getLastLine());

    // Sell some but not all stocks
    controller.sellStocks("jane", "AAPL", "12", "06", "03", "2024");

    controller.portfolioValue("jane", "06", "04", "2024");
    assertEquals("The value of jane on 2024-06-04 was $17567.88",
            this.getLastLine());

    controller.portfolioComposition("jane", "06", "04", "2024");
    assertEquals("<HTML>The composition of jane on 2024-06-04 was:" +
                    "<BR>NFLX: 2.0<BR>NVDA: 12.0<BR>AAPL: 12.0<BR></HTML>",
            this.getLastLine());

    // 06 05
    controller.sellStocks("jane", "AAPL", "12", "06", "03", "2024");

    controller.portfolioValue("jane", "06", "04", "2024");
    assertEquals("The value of jane on 2024-06-04 was $17567.88",
            this.getLastLine());

    controller.portfolioComposition("jane", "06", "04", "2024");
    assertEquals("<HTML>The composition of jane on 2024-06-04 was:" +
                    "<BR>NFLX: 2.0<BR>NVDA: 12.0<BR>AAPL: 12.0<BR></HTML>",
            this.getLastLine());


    // 06 12
    controller.sellStocks("jane", "AAPL", "12", "06", "12", "2024");

    controller.portfolioValue("jane", "06", "13", "2024");
    assertEquals("The value of jane on 2024-06-13 was $2861.84",
            this.getLastLine());

    controller.portfolioComposition("jane", "06", "13", "2024");
    assertEquals("<HTML>The composition of jane on 2024-06-13 was:" +
                    "<BR>NFLX: 2.0<BR>NVDA: 12.0<BR></HTML>",
            this.getLastLine());

    // 06 17
    controller.sellStocks("jane", "AAPL", "12", "06", "17", "2024");

    controller.portfolioValue("jane", "06", "13", "2024");
    assertEquals("The value of jane on 2024-06-13 was $2861.84",
            this.getLastLine());

    controller.portfolioComposition("jane", "06", "13", "2024");
    assertEquals("<HTML>The composition of jane on 2024-06-13 was:" +
                    "<BR>NFLX: 2.0<BR>NVDA: 12.0<BR></HTML>",
            this.getLastLine());

    // 06 17
    controller.sellStocks("jane", "NVDA", "12", "06", "17", "2024");
    controller.portfolioValue("jane", "06", "17", "2024");
    assertEquals("The value of jane on 2024-06-17 was $1351.66",
            this.getLastLine());

    controller.portfolioComposition("jane", "06", "17", "2024");
    assertEquals("<HTML>The composition of jane on 2024-06-17 was:" +
                    "<BR>NFLX: 2.0<BR></HTML>",
            this.getLastLine());

    // 06 18
    controller.sellStocks("jane", "NFLX", "02", "06", "18", "2024");

    controller.portfolioValue("jane", "06", "19", "2024");
    assertEquals("The value of jane on 2024-06-19 was $0.00",
            this.getLastLine());

    controller.portfolioComposition("jane", "06", "19", "2024");
    assertEquals("<HTML>The composition of jane on 2024-06-19 was:" +
                    "<BR></HTML>",
            this.getLastLine());

    controller.savePortfolio("jane", "test/controller/portfolios");
  }



  @Test
  public void buy0Stocks() {
    controller.buyStocks("amy", "AAPL", "0", "04", "04", "2024");
    assertEquals("Must buy a positive number of shares", this.getLastLine());
  }

  @Test
  public void sell0Stocks() {
    controller.sellStocks("amy", "AAPL", "0", "04", "04", "2024");
    assertEquals("This portfolio does not contain any shares of AAPL", this.getLastLine());
  }



  @Test
  public void multiplePortfolios() {
    controller.loadPortfolio("test/controller/portfolios/amy.txt");
    controller.createPortfolio("jane"); // you CAN make a portfolio with the same name, just
    // don't commit it
    controller.buyStocks("jane", "AAPL", "24", "01", "02", "2024");
    controller.buyStocks("amy", "NVDA", "4", "01", "02", "2024");
    controller.buyStocks("amy", "AAPL", "25", "01", "09", "2024");
    controller.buyStocks("jane", "NVDA", "2", "01", "09", "2024");

    controller.portfolioValue("jane", "03", "01", "2024");
    assertEquals("The value of jane on 2024-03-01 was $5957.42", this.getLastLine());
    controller.portfolioComposition("jane", "03", "01", "2024");
    assertEquals("<HTML>The composition of jane on 2024-03-01 was:" +
            "<BR>NVDA: 2.0<BR>AAPL: 24.0<BR></HTML>", this.getLastLine());

    controller.portfolioValue("amy", "03", "01", "2024");
    assertEquals("The value of amy on 2024-03-01 was $7782.66", this.getLastLine());
    controller.portfolioComposition("amy", "03", "01", "2024");
    assertEquals("<HTML>The composition of amy on 2024-03-01 was:<BR>NVDA: 4.0<BR>AAPL:" +
            " 25.0<BR></HTML>", this.getLastLine());

  }

  // Inputs which don't actually exist

  @Test
  public void testInvalidTickerBuyStocks() {
    controller.buyStocks("amy", "I am not a ticker", "24", "04", "30", "2023");
    assertEquals("No price data found for ticker I am not a ticker",
            this.getLastLine());
  }

  @Test
  public void testInvalidPortfolioBuyStocks() {
    controller.buyStocks("the invisible man", "AAPL", "24", "04", "30", "2023");
    assertEquals("No portfolio with name the invisible man exists.",
            this.getLastLine());
  }

  @Test
  public void testInvalidTickerSellStocks() {
    controller.buyStocks("amy", "AAPL", "24", "12", "06", "2023");
    controller.sellStocks("amy", "I am not a ticker", "24", "04", "30", "2023");
    assertEquals("No price data found for ticker I am not a ticker",
            this.getLastLine());
  }

  @Test
  public void testNonNumericStockNumber() {
    controller.buyStocks("amy", "AAPL", "-12", "04", "30", "2023");
    assertEquals("Must buy a positive number of shares",
            this.getLastLine());
  }

  @Test
  public void testBadDateInputMonth() {
    controller.buyStocks("amy", "AAPL", "12", "a", "30", "2023");
    assertEquals("Text '2023-a-30' could not be parsed at index 5",
            this.getLastLine());
  }

  @Test
  public void testInvalidStockToSellNeverMoreStock() {
    controller.sellStocks("amy", "AAPL", "24", "12", "11", "2023");
    assertEquals("This portfolio does not contain any shares of AAPL",
            this.getLastLine());
  }

  @Test
  public void testInvalidStockToSellNoMoreStock() {
    controller.buyStocks("amy", "AAPL", "24", "12", "06", "2023");
    controller.sellStocks("amy", "AAPL", "24", "12", "11", "2023");
    controller.sellStocks("amy", "AAPL", "1", "12", "12", "2023");
    assertEquals("This portfolio does not have 1.0 shares to sell of AAPL on 2023-12-12",
            this.getLastLine());
  }

  @Test
  public void testLoadNonexistentPortfolio() {
    controller.loadPortfolio("");
    assertEquals("No file found at this path. Please enter a valid path.", this.getLastLine());
  }

  @Test
  public void testSaveNonexistentPortfolio() {
    controller.savePortfolio("john", "test/controller/portfolios");
    assertEquals("No portfolio with name john exists.", this.getLastLine());
  }

  @Test
  public void testGetNonexistentPortfolioValue() {
    controller.portfolioValue("john", "12", "06", "2023");
    assertEquals("No portfolio with name john exists.", this.getLastLine());
  }

  @Test
  public void testGetNonexistentPortfolioComposition() {
    controller.portfolioComposition("john", "12", "06", "2023");
    assertEquals("No portfolio with name john exists.", this.getLastLine());
  }

  // Bad date inputs

  @Test
  public void testBadDateBuyStocksMonth() {
    controller.buyStocks("amy", "AAPL", "24", "15", "01", "2023");
    assertEquals("Text '2023-15-01' could not be parsed: " +
                    "Invalid value for MonthOfYear (valid values 1 - 12): 15",
            this.getLastLine());
  }

  @Test
  public void testBadDateBuyStocksYear() {
    controller.buyStocks("amy", "AAPL", "24", "12", "06", "1000");
    assertEquals("AAPL was not open on 1000-12-06",
            this.getLastLine());
  }

  @Test
  public void testBadDateBuyStocksDay29() {
    controller.buyStocks("amy", "AAPL", "24", "02", "29", "2023");
    assertEquals("Text '2023-02-29' could not be parsed: " +
                    "Invalid date 'February 29' as '2023' is not a leap year",
            this.getLastLine());
  }

  @Test
  public void testBadDateBuyStocksDay31() {
    controller.buyStocks("amy", "AAPL", "24", "04", "31", "2023");
    assertEquals("Text '2023-04-31' could not be parsed: Invalid date 'APRIL 31'",
            this.getLastLine());
  }

  @Test
  public void testBadDateSellStocksMonth() {
    controller.sellStocks("amy", "AAPL", "24", "15", "01", "2023");
    assertEquals("Text '2023-15-01' could not be parsed: " +
                    "Invalid value for MonthOfYear (valid values 1 - 12): 15",
            this.getLastLine());
  }

  @Test
  public void testBadDateSellStocksYear() {
    controller.buyStocks("amy", "AAPL", "24", "12", "06", "1000");

    controller.sellStocks("amy", "AAPL", "24", "12", "06", "1000");
    assertEquals("AAPL was not open on 1000-12-06",
            this.getLastLine());
  }

  @Test
  public void testBadDateSellStocksDay29() {
    controller.sellStocks("amy", "AAPL", "24", "02", "29", "2023");
    assertEquals("Text '2023-02-29' could not be parsed: " +
                    "Invalid date 'February 29' as '2023' is not a leap year",
            this.getLastLine());
  }

  @Test
  public void testBadDateSellStocksDay31() {
    controller.sellStocks("amy", "AAPL", "24", "04", "31", "2023");
    assertEquals("Text '2023-04-31' could not be parsed: Invalid date 'APRIL 31'",
            this.getLastLine());
  }


  @Test
  public void testBadPortfolioValueMonth() {
    controller.portfolioValue("amy", "15", "01", "2023");
    assertEquals("Text '2023-15-01' could not be parsed: " +
                    "Invalid value for MonthOfYear (valid values 1 - 12): 15",
            this.getLastLine());
  }

  @Test
  public void testBadPortfolioValueDay29() {
    controller.portfolioValue("amy",  "02", "29", "2023");
    assertEquals("Text '2023-02-29' could not be parsed: " +
                    "Invalid date 'February 29' as '2023' is not a leap year",
            this.getLastLine());
  }

  @Test
  public void testBadPortfolioValueDay31() {
    controller.portfolioValue("amy", "04", "31", "2023");
    assertEquals("Text '2023-04-31' could not be parsed: Invalid date 'APRIL 31'",
            this.getLastLine());
  }


  @Test
  public void testBadPortfolioCompMonth() {
    controller.portfolioComposition("amy", "15", "01", "2023");
    assertEquals("Text '2023-15-01' could not be parsed: " +
                    "Invalid value for MonthOfYear (valid values 1 - 12): 15",
            this.getLastLine());
  }

  @Test
  public void testBadPortfolioCompDay29() {
    controller.portfolioComposition("amy", "02", "29", "2023");
    assertEquals("Text '2023-02-29' could not be parsed: " +
                    "Invalid date 'February 29' as '2023' is not a leap year",
            this.getLastLine());
  }

  @Test
  public void testBadPortfolioCompDay31() {
    controller.portfolioComposition("amy", "04", "31", "2023");
    assertEquals("Text '2023-04-31' could not be parsed: Invalid date 'APRIL 31'",
            this.getLastLine());
  }

  /**
   * Test that passing in null arguments lead to IllegalArgumentExceptions.
   */

  @Test(expected = IllegalArgumentException.class)
  public void testNullArgumentsSetView() {
    controller.setView(null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testNullArgumentsPassInGUI() {
    GUIController testBad = new GUIController(null);
  }

  @Test
  public void testNullArgumentsBuyStocks() {
    controller.buyStocks(null, null, null, null, null, null);
    assertEquals("Arguments passed in cannot be null.", this.getLastLine());
  }

  @Test
  public void testNullArgumentsSellStocks() {
    controller.sellStocks(null, null, null, null, null, null);
    assertEquals("Arguments passed in cannot be null.", this.getLastLine());
  }

  @Test
  public void testNullArgumentsLoadPortfolio() {
    controller.loadPortfolio(null);
    assertEquals("Arguments passed in cannot be null.", this.getLastLine());
  }

  @Test
  public void testNullArgumentsSavePortfolio() {
    controller.savePortfolio(null, null);
    assertEquals("Arguments passed in cannot be null.", this.getLastLine());
  }

  @Test
  public void testNullArgumentsPortfolioValue() {
    controller.portfolioValue(null, null, null, null);
    assertEquals("Arguments passed in cannot be null.", this.getLastLine());
  }

  @Test
  public void testNullArgumentsPortfolioComp() {
    controller.portfolioComposition(null, null, null, null);
    assertEquals("Arguments passed in cannot be null.", this.getLastLine());
  }


}
