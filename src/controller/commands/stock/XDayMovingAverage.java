package controller.commands.stock;

import java.time.LocalDate;
import java.util.Scanner;

import controller.commands.AStockCommand;
import model.StockModel;
import view.StockView;

/**
 * A class to represent the XDayMovingAverage command object.
 */
public class XDayMovingAverage extends AStockCommand {
  private StockModel model;

  /**
   * Creates an XDayMovingAverage object with the given view.
   *
   * @param view the given view
   */
  public XDayMovingAverage(StockView view, StockModel model) {
    super(view);
    this.model = model;
  }

  @Override
  public String run(Scanner sc) {
    String stockTicker = super.getStockTickNameInput(sc);
    LocalDate date = super.getDateInput(sc, "desired");
    int noOfDays = super.getNoOfDaysInput(sc);
    return "The " + noOfDays + "-day moving average for " + stockTicker + " on " + date + " was "
            + String.format("%.2f", model.movingAverage(stockTicker, date, noOfDays));
  }

  @Override
  public String getDescription() {
    return "Check stock's x-day moving average on a given date.";
  }
}
