package model;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * This class is responsible for reading CSV data and converting it into Stock objects.
 */
public class CSVReaderSimple implements MarketRetrieval {
  @Override
  public Stock toStock(String stockName) {
    String apiKey = "ZSLQEIEAP5XSK6N0";
    URL url = null;

    try {
      url = new URL("https://www.alphavantage"
              + ".co/query?function=TIME_SERIES_DAILY"
              + "&outputsize=full"
              + "&symbol"
              + "=" + stockName + "&apikey=" + apiKey + "&datatype=csv");
    }
    catch (MalformedURLException e) {
      throw new RuntimeException("the alphavantage API has either changed or "
              + "no longer works");
    }

    InputStream in = null;

    try {
      in = url.openStream();
    }
    catch (IOException e) {
      throw new IllegalArgumentException("No price data found for " + stockName);
    }

    Scanner sc = new Scanner(in);
    String currentLine;
    String[] lineToStr;
    List<StockState> states = new ArrayList<StockState>();
    List<LocalDate> dates = new ArrayList<LocalDate>();

    if (sc.next().equals("{")) {
      throw new IllegalArgumentException("No price data found for ticker " + stockName);
    }

    sc.nextLine();

    while (sc.hasNext()) {
      currentLine = sc.nextLine();
      lineToStr = currentLine.split(",");
      dates.add(LocalDate.parse(lineToStr[0]));
      states.add(new StockState(Double.parseDouble(lineToStr[1]), Double.parseDouble(lineToStr[2]),
              Double.parseDouble(lineToStr[3]), Double.parseDouble(lineToStr[4])));
    }
    sc.close();
    return new SimpleStock(dates, states, stockName);
  }
}