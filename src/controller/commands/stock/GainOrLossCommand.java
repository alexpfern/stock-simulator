package controller.commands.stock;

import java.time.LocalDate;
import java.util.Scanner;

import controller.commands.AStockCommand;
import model.StockModel;
import view.StockView;

/**
 * A class to represent the GainOrLossCommand command object.
 */
public class GainOrLossCommand extends AStockCommand {
  private StockModel model;

  /**
   * Creates an GainOrLossCommand object with the given view.
   *
   * @param view the given view
   */
  public GainOrLossCommand(StockView view, StockModel model) {
    super(view);
    this.model = model;
  }

  @Override
  public String run(Scanner sc) {
    String stockTicker = super.getStockTickNameInput(sc);
    LocalDate start = super.getDateInput(sc, "start");
    LocalDate end = super.getDateInput(sc, "end");
    return stockTicker + " saw a change of " + String.format("%.2f",
            model.changeOverTime(stockTicker, start, end)) + " from " + start + " to " + end;
  }

  @Override
  public String getDescription() {
    return "Check stock's gain/loss over a period of time.";
  }
}

