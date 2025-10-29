package model;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Represents a DatedPortfolio object, where stocks can be purchased and sold on specific dates.
 * Transactions are logged through mapping stocks to a second map of dates to doubles, representing
 * purchase/sale values for that stock on certain dates.
 */
public class DatedPortfolioImpl implements DatedPortfolio {
  private final Map<Stock, Map<LocalDate, Double>> inventory;

  public DatedPortfolioImpl() {
    inventory = new HashMap<Stock, Map<LocalDate, Double>>();
  }

  @Override
  public void buySharesOf(Stock stock, int shares, LocalDate date) {
    if (shares <= 0) {
      throw new IllegalArgumentException("Must buy a positive number of shares");
    }
    if (!inventory.containsKey(stock)) {
      inventory.put(stock, new HashMap<LocalDate, Double>());
    }
    this.chronological(stock, date);
    stock.getClosingPrice(date);
    inventory.get(stock).put(date, (double) shares);
  }

  @Override
  public void sellSharesOf(Stock stock, double shares, LocalDate date) {
    if (!inventory.containsKey(stock)) {
      throw new IllegalArgumentException("This portfolio does not contain any shares of "
              + stock.getName());
    }
    if (shares <= 0) {
      throw new IllegalArgumentException("Must sell a positive number of shares");
    }
    this.chronological(stock, date);
    stock.getClosingPrice(date);
    if (this.totalShares(stock) < shares) {
      throw new IllegalArgumentException("This portfolio does not have " + shares + " shares to " +
              "sell of " + stock.getName() + " on " + date);
    }
    inventory.get(stock).put(date, - (double) shares);
  }

  @Override
  public Map<String, Double> composition(LocalDate date) {
    Map<String, Double> comp = new HashMap<String, Double>();
    for (Map.Entry<Stock, Map<LocalDate, Double>> entry : inventory.entrySet()) {
      double shares = 0.0;
      for (Map.Entry<LocalDate, Double> transaction : entry.getValue().entrySet()) {
        if (!date.isBefore(transaction.getKey())) {
          shares += transaction.getValue();
        }
      }
      if (shares > 0) {
        comp.put(entry.getKey().getName(), shares);
      }
    }
    return comp;
  }

  @Override
  public Map<String, Double> valueDistribution(LocalDate date) {
    Map<String, Double> dist = new HashMap<String, Double>();
    for (Map.Entry<Stock, Map<LocalDate, Double>> entry : inventory.entrySet()) {
      double value = this.valueOnDate(entry.getKey(), date);
      if (value > 0) {
        dist.put(entry.getKey().getName(), value);
      }
    }
    return dist;
  }

  @Override
  public double getTotalPrice(LocalDate dateOfInquiry) {
    double total = 0.0;
    for (Map.Entry<Stock, Map<LocalDate, Double>> entry : inventory.entrySet()) {
      total += this.valueOnDate(entry.getKey(), dateOfInquiry);
    }
    return total;
  }

  @Override
  public void rebalancePortfolio(LocalDate date, Map<Stock, Integer> weights) {
    int sum = 0;
    for (Integer i : weights.values()) {
      if (i <= 0) {
        throw new IllegalArgumentException("All weights must be positive");
      }
      sum += i;
    }
    if (sum != 100) {
      throw new IllegalArgumentException("Weights must add up to 100");
    }
    double total = this.getTotalPrice(date);
    for (Map.Entry<Stock, Integer> entry : weights.entrySet()) {
      Stock stock = entry.getKey();
      Integer weight = entry.getValue();
      double goalValue = total * weight / 100;
      double currentValue = this.totalShares(stock) * stock.getClosingPrice(date);
      this.chronological(stock, date);
      if (currentValue < goalValue || currentValue > goalValue) {
        double newShares = (total * weight / 100) / stock.getClosingPrice(date)
                - this.totalShares(stock);
        this.inventory.get(entry.getKey()).put(date, newShares);
      }
    }
  }

  @Override
  public void savePortfolio(String path, String name) {
    StringBuilder builder = new StringBuilder();
    builder.append(name + System.lineSeparator() + "{" + System.lineSeparator());
    for (Map.Entry<Stock, Map<LocalDate, Double>> entry : inventory.entrySet()) {
      builder.append("<" + System.lineSeparator() + entry.getKey().getName()
              + System.lineSeparator());
      for (Map.Entry<LocalDate, Double> transaction : entry.getValue().entrySet()) {
        builder.append(transaction.getKey() + "," + transaction.getValue()
                + System.lineSeparator());
      }
      builder.append(">" + System.lineSeparator());
    }
    builder.append("}");

    path = path + "/" + name + ".txt";
    String content = builder.toString();
    File file = new File(path);
    try {
      if (!file.createNewFile()) {
        throw new IllegalArgumentException("A file with this name already exists.");
      }
      else {
        FileWriter fw = new FileWriter(file.getAbsoluteFile());
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write(content);
        bw.close();
      }
    }
    catch (IOException e) {
      throw new IllegalArgumentException("Could not create file. Please enter a valid path.");
    }
  }

  private void chronological(Stock stock, LocalDate date) {
    for (LocalDate storedDate : inventory.get(stock).keySet()) {
      if (!date.isAfter(storedDate)) {
        throw new IllegalArgumentException("Transactions must be performed chronologically. "
                + "Please choose a date after that of the most recent transaction involving "
                + stock.getName() + ".");
      }
    }
  }

  private double valueOnDate(Stock stock, LocalDate date) {
    double value = 0.0;
    if (!date.isBefore(stock.firstDayOpen())) {
      for (Map.Entry<LocalDate, Double> transaction : this.inventory.get(stock).entrySet()) {
        LocalDate dateTemp = date;
        boolean complete = false;
        while (!complete) {
          try {
            if (!date.isBefore(transaction.getKey())) {
              value += transaction.getValue() * stock.getClosingPrice(dateTemp);
            }
            complete = true;
          } catch (IllegalArgumentException e) {
            dateTemp = dateTemp.minusDays(1);
          }
        }
      }
    }
    return value;
  }

  private double totalShares(Stock stock) {
    double total = 0.0;
    for (Map.Entry<LocalDate, Double> transaction : this.inventory.get(stock).entrySet()) {
      total += transaction.getValue();
    }
    return total;
  }


  private Period getDurationBetweenPlots(LocalDate d1, LocalDate d2) {


    LocalDate startingDay = LocalDate.of(1970, 1, 1);
    if (d1.isBefore(startingDay) || d2.isBefore(startingDay)) {
      throw new IllegalArgumentException("Cannot compute pre-1970s stocks.");
    }

    Long day1 = d1.toEpochDay();
    Long day2 = d2.toEpochDay();

    int timeBetweenDates = Math.toIntExact(day2 - day1);
    if (timeBetweenDates > 547500) {
      throw new IllegalArgumentException("Must be less than 1500 years ago.");
    }

    if (timeBetweenDates < 0) {
      throw new IllegalArgumentException("Invalid duration. ");
    }

    final int[] dayLimits = {0, 30, 35, 183, 974, 3650, 9125, 45725, 109500};
    final Period[] durations = {Period.ofDays(1), // 0 - 30 days / 0
            Period.ofDays(5), // 30 - 5 weeks / 30
            Period.ofDays(7), // 5 - 7 weeks / 35
            Period.ofMonths(1),//7 - 20 months / 183
            Period.ofMonths(3),//20 - 32 months / 974
            Period.ofMonths(6), // 32 -> 10 years / 3650
            Period.ofYears(1), // 10 years -> 25 years / 9125
            Period.ofYears(5), // 25 years -> 125 years / 45625
            Period.ofYears(10) // 125 years -> 300 years / 109500
    };

    int i = 0;
    while (dayLimits[i] < timeBetweenDates) {
      i++;
    }
    return durations[i - 1];
  }

  private ArrayList<LocalDate> getArrayOfDates(Period betweenDates, LocalDate date1, LocalDate
          date2) {
    ArrayList<LocalDate> dates = new ArrayList<>();
    LocalDate iter = date1.minus(betweenDates);

    while (iter.isBefore(date2)) {
      iter = iter.plus(betweenDates);
      try {
        double res = this.getTotalPrice(iter);
        dates.add(iter);
      }
      catch (Exception e) {
        if (iter.getDayOfWeek().equals(DayOfWeek.SATURDAY)) {
          iter = iter.plusDays(2);
        }
        else {
          iter = iter.plusDays(1);
        }
      }
    }
    return dates;
  }

  private ArrayList<Double> getArrayOfPrices(ArrayList<LocalDate> dates) {
    ArrayList<Double> prices = new ArrayList<Double>();
    double max = this.getTotalPrice(dates.get(0));
    for (LocalDate date : dates) {
      double res = this.getTotalPrice(date);
      if (res > max) {
        max = res;
      }
      prices.add(this.getTotalPrice(date));
    }
    prices.add(0, max);
    return prices;
  }

  private String[] getDateLabels(ArrayList<LocalDate> listOfDates,  Period betweenDates) {
    String[] dateLabels = new String[listOfDates.size()];

    // 0 -> 3 month intervals
    // day/month
    //
    // 3 -> 1 year intervals
    // month/year
    //
    // 1 year + intervals
    // year

    int totalInDays = (int) ((betweenDates.getYears() * 365)
            + ((int) betweenDates.getMonths() * 30.5)
            + betweenDates.getDays());

    if (totalInDays < 30) { // day/month; must be less than 3mo
      for (int i = 0; i < listOfDates.size(); i++) {
        String month = String.format("%02d", listOfDates.get(i).getMonthValue());
        String day = String.format("%02d", listOfDates.get(i).getDayOfMonth());
        dateLabels[i] = month + "/" + day;
      }
    }

    else if (totalInDays < 120) { // day/month is 3
      for (int i = 0; i < listOfDates.size(); i++) {
        String month = String.format("%02d", listOfDates.get(i).getMonthValue());
        String day = String.format("%02d", listOfDates.get(i).getMonthValue());
        String year = String.format("%02d", listOfDates.get(i).getYear());

        dateLabels[i] = month + "/" + day + "/" + year;
      }
    }

    else if (totalInDays < 200) { // month/year; must be 6mo/less
      for (int i = 0; i < listOfDates.size(); i++) {
        dateLabels[i] =
                listOfDates.get(i).getMonth()
                        .getDisplayName(TextStyle.SHORT, Locale.forLanguageTag("en"))
                        + " " + listOfDates.get(i).getYear();
      }
    }

    else { // yearly
      for (int i = 0; i < listOfDates.size(); i++) {
        dateLabels[i] = listOfDates.get(i).getYear() + "";
      }
    }

    return dateLabels;
  }

  private int[] getAsterisksArr(ArrayList<Double> arrayOfPrices, int scale) {
    int[] asterisks = new int[arrayOfPrices.size()];

    for (int i = 0; i < arrayOfPrices.size(); i++) {
      asterisks[i] = (int) Math.ceil(arrayOfPrices.get(i) / scale);
    }

    return asterisks;
  }

  @Override
  public String buildBarGraph(String portfolioName, LocalDate startDate, LocalDate endDate) {
    Period betweenDates = getDurationBetweenPlots(startDate, endDate);
    ArrayList<LocalDate> listOfDates = getArrayOfDates(betweenDates, startDate, endDate);
    ArrayList<Double> arrayOfPrices = getArrayOfPrices(listOfDates);

    double max = arrayOfPrices.remove(0);
    int scale = (int) Math.pow(10, ((int) Math.log10((int) max)) - 1);

    if ((max / scale) > 50) {
      scale *= 2;
    }

    String[] dateLabels = getDateLabels(listOfDates, betweenDates);
    int[] asterisks = this.getAsterisksArr(arrayOfPrices, scale);

    StringBuilder chart = new StringBuilder();

    chart.append("Performance of portfolio " + portfolioName
            + " from " + startDate.toString() + " to " + endDate.toString() +
            System.lineSeparator());
    for (int i = 0; i < listOfDates.size(); i++) {
      chart.append(dateLabels[i] + ": ");
      chart.append("*".repeat(asterisks[i]));
      chart.append(System.lineSeparator());
    }

    chart.append(System.lineSeparator());
    chart.append(System.lineSeparator());
    chart.append("Scale: * = " + scale + System.lineSeparator());

    return chart.toString();
  }


}
