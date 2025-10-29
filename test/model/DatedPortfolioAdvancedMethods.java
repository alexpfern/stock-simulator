package model;

import model.DatedPortfolio;
import model.DatedPortfolioImpl;
import model.Portfolio;
import model.DatedStockModel;
import model.DatedStockModelImpl;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.util.HashMap;

import static org.junit.Assert.assertEquals;

/**
 * This class exists to test some of the more advanced new features, including:
 * - Persist a portfolio so that it can be saved and loaded
 * - Rebalancing
 * - Bar graph performance over time
 */
public class DatedPortfolioAdvancedMethods {

  DatedStockModel mod;
  LocalDate date;
  final String[] NasdaqNames = {"AAPL", "DIS", "JNJ", "NFLX", "TSLA", "AMZN",
          "DOW", "KHC", "NVDA", "V", "CMG", "GOOG", "META", "SPOT", "WMT", "DELL",
          "INTC", "MSFT", "TGT", "XOM"};

  @Before
  public void setup() {
    DatedStockModel flipflop = new DatedStockModelImpl();
    mod = new DatedStockModelImpl();
    date = LocalDate.of(2018,10,1);


  }

  // goes as long as names[]
  /**
   * This method buys a user-generated amount of stocks once per day and returns the stock model.
   */


  private HashMap<String, Integer>  generateHashmap(int[] weights) {
    HashMap<String, Integer> portfolio = new HashMap<>();
    for (int i = 0; i < weights.length; i++) {
      portfolio.put(NasdaqNames[i], weights[i]);
    }
    return portfolio;
  }


}
