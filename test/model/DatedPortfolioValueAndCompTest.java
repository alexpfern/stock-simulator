package model;
import model.DatedStockModel;
import model.DatedStockModelImpl;

import org.junit.Before;
import org.junit.Test;

import java.time.DateTimeException;
import java.time.LocalDate;


import static org.junit.Assert.assertEquals;

/**
 * This class exists to test the methods related to the value and composition of portfolios.
 * The following features will be tested:
 *  - Purchasing shares
 *  - Selling shares
 *  - Getting portfolio composition
 *  - Determining portfolio value
 */
public class DatedPortfolioValueAndCompTest {

  DatedStockModel stockModel;
  LocalDate today; // idk why I called it today, it's in 2016
  String stockName;
  double stockPrice;

  @Before
  public void setUp() throws Exception {
    stockModel = new DatedStockModelImpl();
    stockModel.createPortfolio("amy");
    stockName = "AAPL";
    stockPrice = 96.43; // stock price on 02/01/2016
    today = LocalDate.of(2016, 02, 01);
  }

  @Test(expected = IllegalArgumentException.class)
  public void ThrowErrorForNonexistentStockTicker()  {
    stockModel.buyShares("amy", "nonexistent", 20, today);
  }

  @Test(expected = IllegalArgumentException.class)
  public void ThrowErrorForNonexistentPortfolio()  {
    stockModel.buyShares("jared", "nonexistent", 20, today);
  }

  @Test(expected = IllegalArgumentException.class)
  public void ThrowErrorForBadShares()  {
    stockModel.buyShares("jared", "nonexistent", -20, today);
  }

  @Test(expected = IllegalArgumentException.class)
  public void ThrowErrorForBadDate()  {
    stockModel.buyShares("jared", "nonexistent", -20, null);
  }

  @Test(expected = DateTimeException.class)
  public void ThrowErrorForBadDate29()  {
    stockModel.buyShares("jared", "nonexistent", -20, LocalDate.of(2013, 02, 29));
  }



  @Test(expected = IllegalArgumentException.class) // CHANGE WITH NEW CODE
  public void BuyNSell0Shares()  {
    stockModel.buyShares("amy", stockName, 0, today);
    stockModel.sellShares("amy", stockName, 0, today.plusDays(1));
    assertEquals(0, stockModel.portComposition("amy", today).get(stockName), 0.1);
    assertEquals(0 * stockPrice,
            stockModel.portValueDistribution("amy", today.plusDays(1)).get(stockName), 0.1);
    assertEquals(0, stockModel.portfolioValue("amy", today.plusDays(1)), 0.1);
  }

  @Test(expected = IllegalArgumentException.class)
  public void Sell0Shares()  {
    stockModel.sellShares("amy", stockName, 0, today);
  }

  @Test
  public void CorrectNumberOfShares()  { // multiple transactions
    stockModel.buyShares("amy", stockName, 42, today);
    double resultingShares = stockModel.portComposition("amy", today).get(stockName);
    double resultingValue = stockModel.portValueDistribution("amy", today).get(stockName);
    assertEquals(42, resultingShares, 0.1);
    assertEquals(42 * stockPrice, resultingValue, 0.1);
    assertEquals(42 * stockPrice, stockModel.portfolioValue("amy", today), 0.1);


    LocalDate newDate = LocalDate.of(2016, 02, 02);
    stockModel.buyShares("amy", "AMZN",
            42, newDate);
    double resultingSharesNext = stockModel.portComposition("amy",
            newDate).get("AMZN");

    double resultingValueNext = stockModel.portValueDistribution("amy",
            newDate).get("AMZN");
    assertEquals(42, resultingSharesNext, 0.1);
    // 552.1 = stock price that day of amzn
    assertEquals(42 * 552.1, resultingValueNext, 0.1);
    assertEquals(2318+1732, stockModel.portfolioValue("amy", today), 0.1);
                          // AMZN + AAPL

    // no mutation
    assertEquals(42, resultingShares, 0.1);
    assertEquals(42 * stockPrice, resultingValue, 0.1);

    stockModel.sellShares("amy", "AMZN",
            42, newDate.plusDays(1));

    assertEquals(0, stockModel.portComposition("amy",
            newDate.plusDays(2)).get("AMZN"), 0.1);
    assertEquals(0, stockModel.portValueDistribution("amy",
            newDate.plusDays(2)).get("AMZN"), 0.1);
    assertEquals(42 * stockPrice, stockModel.portfolioValue("amy", today), 0.1);

    // No mutation after selling
    assertEquals(42, stockModel.portComposition("amy", newDate.plusDays(3)).get(stockName), 0.1);
    assertEquals(42 * 94, // stock price changes
            stockModel.portValueDistribution("amy", newDate.plusDays(3)).get(stockName), 1);
  }

  @Test(expected = IllegalArgumentException.class)
  public void BuyFromBeforeError()  {
    stockModel.buyShares("amy", stockName, 42, today);
    double resultingShares = stockModel.portComposition("amy", today).get(stockName);
    double resultingValue = stockModel.portValueDistribution("amy", today).get(stockName);

    LocalDate newDate = LocalDate.of(2016, 01, 06);
    stockModel.buyShares("amy", "AMZN",
            42, newDate);
  }


  @Test
  public void BuyingMoreSharesYouAlreadyHave ()  {
    stockModel.buyShares("amy", stockName, 20, today);
    stockModel.buyShares("amy", stockName, 20, today.plusDays(1));
    stockModel.buyShares("amy", "AMZN", 20, today.plusDays(2));
    stockModel.buyShares("amy", stockName, 20, today.plusDays(3));

    double resultingShares = stockModel.portComposition("amy", today.plusDays(4)).get("AAPL");
    double resultingValue = stockModel.portValueDistribution("amy", today).get(stockName);

    assertEquals(60, resultingShares, 0.1);
    assertEquals(20.0 * stockPrice, resultingValue, 0.1);
    assertEquals(1928.6, stockModel.portfolioValue("amy", today), 0.1);

  }

  @Test
  public void buyThenSellAllYourShares()  {
    stockModel.buyShares("amy", stockName, 20, today);
    stockModel.buyShares("amy", stockName, 20, today.plusDays(1));
    stockModel.buyShares("amy", "AMZN", 20, today.plusDays(2));
    stockModel.buyShares("amy", stockName, 20, today.plusDays(3));


    // 60 -> 40 SHARES AAPL
    stockModel.sellShares("amy", stockName, 20, today.plusDays(4));
    assertEquals(40,
            stockModel.portComposition("amy", today.plusDays(7)).get(stockName),
            1);
    assertEquals(40 * 95, // approx stock price
            stockModel.portValueDistribution("amy", today.plusDays(8)).get(stockName),
            1);


    // 40 -> 20 SHARES AAPL
    stockModel.sellShares("amy", stockName, 20, today.plusDays(10));
    assertEquals(20,
            stockModel.portComposition("amy", today.plusDays(11)).get(stockName),
            0.1);
    assertEquals(1932,
            stockModel.portValueDistribution("amy", today.plusDays(15)).get(stockName),
            1);


    // 20 SHARES SOLD AMZN DOESN'T CHANGE AAPL SHARES
    stockModel.sellShares("amy", "AMZN", 20, today.plusDays(15));
    assertEquals(20,
            stockModel.portComposition("amy", today.plusDays(16)).get(stockName),
            0.1);
    assertEquals(1925,
            stockModel.portValueDistribution("amy", today.plusDays(17)).get(stockName),
            1);


    // 0 SHARES AAPL
    stockModel.sellShares("amy", stockName, 20, today.plusDays(17));
    assertEquals(0,
            stockModel.portComposition("amy", today.plusDays(21)).get(stockName),
            0.1);
    assertEquals(0,
            stockModel.portValueDistribution("amy", today.plusDays(22)).get(stockName),
            0.1);

  }

  @Test
  public void BuyFiveSharesOfManyThings()  {
    stockModel.buyShares("amy", stockName, 5, today);
    stockModel.buyShares("amy", "TSLA", 5, today.plusDays(1));
    stockModel.buyShares("amy", "GOOG", 5, today.plusDays(2));
    stockModel.buyShares("amy", "META", 5, today.plusDays(3));
    stockModel.buyShares("amy", "NVDA", 5, today.plusDays(4));

    double resultingShares = stockModel.portComposition("amy", today).get(stockName);
    double resultingValue = stockModel.portValueDistribution("amy", today).get(stockName);
    assertEquals(5.0, resultingShares, 0.1);
    assertEquals(482.15, resultingValue, 0.1);
    assertEquals(5353.45, stockModel.portfolioValue("amy", today.plusDays(4)), 0.1);
  }

  @Test
  public void BuyThenSell5SharesDateHistory()  {
    stockModel.buyShares("amy", stockName, 5, today);
    stockModel.buyShares("amy", "TSLA", 5, today.plusDays(1));
    stockModel.buyShares("amy", "GOOG", 5, today.plusDays(2));
    stockModel.buyShares("amy", "META", 5, today.plusDays(3));
    stockModel.buyShares("amy", "NVDA", 5, today.plusDays(4));


    stockModel.sellShares("amy", stockName, 5, today.plusDays(7));
    stockModel.sellShares("amy", "TSLA", 5, today.plusDays(8));
    stockModel.sellShares("amy", "GOOG", 5, today.plusDays(9));
    stockModel.sellShares("amy", "META", 5, today.plusDays(10));
    stockModel.sellShares("amy", "NVDA", 5, today.plusDays(11));

    double resultingSharesNoChange = stockModel.portComposition("amy", today.plusDays(0)).get(stockName);
    double resultingValueNoChange = stockModel.portValueDistribution("amy", today.plusDays(0)).get(stockName);
    assertEquals(5, resultingSharesNoChange, 0.1);
    assertEquals(5 * stockPrice, resultingValueNoChange, 0.1);
    assertEquals(5353.45, stockModel.portfolioValue("amy", today.plusDays(4)), 0.1);

    double resultingShares = stockModel.portComposition("amy", today.plusDays(10)).get(stockName);
    double resultingValue = stockModel.portValueDistribution("amy", today.plusDays(10)).get(stockName);
    assertEquals(0, resultingShares, 0.1);
    assertEquals(0, resultingValue, 0.1);
    assertEquals(0, stockModel.portfolioValue("amy", today.plusDays(15)), 0.1);

  }

  @Test
  public void BuyOnlyOneShare()  {
    stockModel.buyShares("amy", stockName, 1, today);
    double resultingShares = stockModel.portComposition("amy", today).get(stockName);
    double resultingValue = stockModel.portValueDistribution("amy", today).get(stockName);
    assertEquals(1.0, resultingShares, 0.1);
    assertEquals(stockPrice, resultingValue, 0.1);
    assertEquals(stockPrice, stockModel.portfolioValue("amy", today), 0.1);

  }
  @Test
  public void BuyThenSellOnlyOneShare()  {
    stockModel.buyShares("amy", stockName, 1, today);
    stockModel.sellShares("amy", stockName, 1, today.plusDays(1));

    double resultingShares = stockModel.portComposition("amy", today.plusDays(1)).get(stockName);
    double resultingValue = stockModel.portValueDistribution("amy", today.plusDays(1)).get(stockName);
    assertEquals(0, resultingShares, 0.1);
    assertEquals(0, resultingValue, 0.1);
    assertEquals(0, stockModel.portfolioValue("amy", today.plusDays(1)), 0.1);

  }


  @Test(expected = IllegalArgumentException.class)
  public void ThrowErrorForSellingNegativeShares()  {
    stockModel.sellShares("amy", stockName, -20, today);
  }

  @Test(expected = IllegalArgumentException.class)
  public void ThrowErrorForSellingNonexistentStockticker()  {
    stockModel.sellShares("amy", "nonexistent", 20, today);
  }


  @Test(expected = IllegalArgumentException.class)
  public void SellAndPurchase0Shares()  {
    stockModel.buyShares("amy", stockName, 0, today.plusDays(1));
    double resultingShares = stockModel.portComposition("amy", today.plusDays(2)).get(stockName);
    double resultingValue = stockModel.portValueDistribution("amy", today.plusDays(2)).get(stockName);
    stockModel.sellShares("amy", stockName, 0, today.plusDays(3));
    double resultingSharesNext = stockModel.portComposition("amy", today.plusDays(4)).get(stockName);
    double resultingValueNext = stockModel.portValueDistribution("amy", today.plusDays(4)).get(stockName);
    assertEquals(resultingShares, resultingSharesNext, 0.1);
    assertEquals(resultingValue, resultingValueNext, 0.1);
    assertEquals(0, resultingValueNext, 0.1);
    assertEquals(0, resultingSharesNext, 0.1);
    assertEquals(0, stockModel.portfolioValue("amy", today.plusDays(1)), 0.1);
  }


}
