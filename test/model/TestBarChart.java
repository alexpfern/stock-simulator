package model;

import static org.junit.Assert.assertEquals;
import org.junit.Test;
import org.junit.Before;

import java.time.LocalDate;

/**
 * Helps test the Bar Chart method, allowing for more reliable chart generation.
 */
public class TestBarChart {

  DatedStockModel amy;
  DatedStockModel josh;
  LocalDate amyDate;
  LocalDate joshDate;

  @Before
  public void setUp() throws Exception {
    amy = new DatedStockModelImpl();
    amy.createPortfolio("amy");
    amyDate = LocalDate.of(2016, 02, 01);
    joshDate = LocalDate.of(2021, 11, 1);


    amy.buyShares("amy", "AAPL", 30, amyDate);
    amy.buyShares("amy", "NVDA", 25, amyDate.plusDays(1));
    amy.buyShares("amy", "GOOG", 1, amyDate.plusDays(1));


    amy.buyShares("amy", "AAPL", 120, joshDate);
    amy.buyShares("amy", "NVDA", 5, joshDate.plusDays(1));
    amy.buyShares("amy", "GOOG", 30, joshDate.plusDays(1));


    josh = new DatedStockModelImpl();
    josh.createPortfolio("josh");


    josh.buyShares("josh", "NFLX", 500, joshDate);
    josh.buyShares("josh", "NVDA", 1000, joshDate.plusDays(1));
    josh.buyShares("josh", "GOOG", 30000, joshDate.plusDays(2));

  }

  @Test
  public void testOverYearlyGrowth() {
    String chart = amy.buildBarChart("amy", LocalDate.of(2021, 01, 04), LocalDate.of(2021, 12, 27));
    String[] chartOutput = chart.split(System.lineSeparator());
    assertEquals("Performance of portfolio amy from 2021-01-04 to 2021-12-27", chartOutput[0]);
    assertEquals("01/01/2021: **", chartOutput[1]);
    assertEquals("01/01/2022: *************", chartOutput[chartOutput.length - 4]);
    assertEquals("Scale: * = 10000", chartOutput[chartOutput.length - 1]);
  }

  @Test
  public void testOverQuarterlyGrowth() {
    String chart = amy.buildBarChart("amy",
            LocalDate.of(2021, 01, 04), LocalDate.of(2021, 04, 01));
    String[] chartOutput = chart.split(System.lineSeparator());
    assertEquals("Performance of portfolio amy from 2021-01-04 to 2021-04-01", chartOutput[0]);
    assertEquals("01/04: *******************", chartOutput[1]);
    assertEquals("04/05: ********************", chartOutput[chartOutput.length - 4]);
    assertEquals("Scale: * = 1000", chartOutput[chartOutput.length - 1]);
  }

  @Test
  public void testOverMonthGrowth() {
    String chart = josh.buildBarChart("josh",
            LocalDate.of(2023, 3, 1), LocalDate.of(2023, 03, 31));
    String[] chartOutput = chart.split(System.lineSeparator());
    assertEquals("Performance of portfolio josh from 2023-03-01 to 2023-03-31", chartOutput[0]);
    assertEquals("03/01: *******************************", chartOutput[1]);
    assertEquals("03/31: ************************************", chartOutput[chartOutput.length
            - 4]);
    assertEquals("Scale: * = 100000", chartOutput[chartOutput.length - 1]);
  }

  @Test
  public void testOverTwoDayGrowth() {
    String chart = josh.buildBarChart("josh",
            LocalDate.of(2023, 3, 1), LocalDate.of(2023, 3, 3));
    String[] chartOutput = chart.split(System.lineSeparator());
    assertEquals("Performance of portfolio josh from 2023-03-01 to 2023-03-03", chartOutput[0]);
    assertEquals("03/01: *******************************", chartOutput[1]);
    assertEquals("03/03: *********************************", chartOutput[chartOutput.length - 4]);
    assertEquals("Scale: * = 100000", chartOutput[chartOutput.length - 1]);
  }

  @Test(expected = Exception.class)
  public void testErrCantGetOneDayGrowth() {
    String chart =  josh.buildBarChart("josh",
            LocalDate.of(2023, 3, 1), LocalDate.of(2023, 03, 1));
  }

  @Test(expected = IllegalArgumentException.class)
  public void testErrCantGoBackInTime() {
    String chart =  josh.buildBarChart("josh",
            LocalDate.of(2023, 3, 1), LocalDate.of(2023, 1, 31));
  }

  @Test(expected = IllegalArgumentException.class)
  public void testErrCantBeBefore1970() {
    String chart =  josh.buildBarChart("josh",
            LocalDate.of(1960, 3, 1), LocalDate.of(2023, 1, 31));

  }



  @Test
  public void testBigChangesPortfolio() {
    josh.sellShares("josh", "NFLX", 500, joshDate.plusDays(30));
    josh.sellShares("josh", "NVDA", 1000, joshDate.plusDays(30));
    josh.sellShares("josh", "GOOG", 30000, joshDate.plusDays(30));
    String chart = josh.buildBarChart("josh", joshDate, joshDate.plusDays(60));
    String[] chartOutput = chart.split(System.lineSeparator());
    assertEquals("Performance of portfolio josh from 2021-11-01 to 2021-12-31", chartOutput[0]);
    assertEquals("11/01: *", chartOutput[1]);
    assertEquals("01/03: ", chartOutput[chartOutput.length - 4]);
    assertEquals("Scale: * = 2000000", chartOutput[chartOutput.length - 1]);
  }
}
