package controller.commands;

import java.time.LocalDate;
import java.util.Scanner;
import view.StockView;

/**
 * Represents an abstract StockCommand; it implements the IStockCommand, and, since it's abstract,
 * it can't be instantiated; however, it contains commands pertaining to the input of certain
 * fields, such as stock name or date, that help reuse code in each of the StockCommand classes.
 */
public abstract class AStockCommand implements IStockCommand {
  private final StockView view;

  /**
   * Creates an AStockCommand object with the given view.
   *
   * @param view the given view
   */
  public AStockCommand(StockView view) {
    this.view = view;
  }

  protected String getStockTickNameInput(Scanner sc) {
    this.write("Please enter the stock ticker name: ");
    return sc.next();
  }

  protected LocalDate getDateInput(Scanner sc, String nameOfDate) {
    this.write("Please enter the " + nameOfDate + " date "
            + "for consideration in this format (YYYY-MM-DD): ");
    String startDate = sc.next();
    // Gets the date from the String
    String[] futureInts = startDate.split("-");
    if (futureInts.length != 3 || futureInts[0].length() != 4 || futureInts[1].length() != 2
            || futureInts[2].length() != 2) {
      throw new IllegalArgumentException("Bad date input; always do YYYY-MM-DD");
    } else {
      try {
        return LocalDate.parse(startDate);
      }
      catch (NumberFormatException e) {
        throw new IllegalArgumentException("Date must only have numbers in it");
      }
    }
  }

  protected int getNoOfDaysInput(Scanner sc) {
    return this.messageAndNumberInput("Please enter the number of days: ", sc);
  }

  protected int getNoOfStocksInput(Scanner sc) {
    return this.messageAndNumberInput("Please enter the number of shares: ", sc);
  }

  protected int messageAndNumberInput(String msg, Scanner sc) {
    this.write(msg);
    return this.processInteger(sc.next());
  }

  protected String getPortfolioName(Scanner sc) {
    this.write("Please enter the portfolio name: ");
    return sc.next();
  }

  protected void write(String msg) {
    view.printMessage(msg);
  }

  private int processInteger(String ln) {
    int result = 0;
    try {
      result = Integer.parseInt(ln);
    }
    catch (NumberFormatException e) {
      throw new IllegalArgumentException("Must enter a valid integer number");
    }
    return result;
  }
}
