package controller.commands.stock;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import controller.commands.AStockCommand;
import model.StockModel;
import view.StockView;

/**
 * A class to represent the XDayCrossoverList command object.
 */
public class XDayCrossoverList extends AStockCommand {
  private StockModel model;

  /**
   * Creates an XDayCrossOverList object with the given view.
   *
   * @param view the given view
   */
  public XDayCrossoverList(StockView view, StockModel model) {
    super(view);
    this.model = model;
  }

  @Override
  public String run(Scanner sc) {
    String stockTicker = super.getStockTickNameInput(sc);
    LocalDate startDate = super.getDateInput(sc, "start");
    LocalDate endDate = super.getDateInput(sc, "end");
    int noOfDays = super.getNoOfDaysInput(sc);
    List<LocalDate> ans = model.crossovers(stockTicker, startDate, endDate, noOfDays);
    return "In the given period, " + stockTicker + " had " + noOfDays + "-day crosssovers on the "
            + "following dates: " + ans;
  }

  @Override
  public String getDescription() {
    return "Find the dates which had x-day crossovers in a certain period of time.";
  }
}
