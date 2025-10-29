package controller.commands.portfolio;

import java.time.LocalDate;
import java.util.Scanner;

import controller.commands.APortfolioCommand;
import model.StockModel;
import view.StockView;

/**
 * A class to represent the method of obtaining the value of a portfolio.
 */
public class PortfolioValueCommand extends APortfolioCommand {
  private StockModel model;

  /**
   * Creates an PortfolioValueCommand object with the given view and model.
   *
   * @param view the given view
   * @param model the given model
   */
  public PortfolioValueCommand(StockView view, StockModel model) {
    super(view);
    this.model = model;
  }

  @Override
  public String run(Scanner sc) {
    String portfolioName = super.getPortfolioName(sc);
    LocalDate desiredDate = super.getDateInput(sc, "desired");
    return "Value of portfolio " + portfolioName + " on " + desiredDate + " was " +
            String.format("%.2f", model.portfolioValue(portfolioName, desiredDate));
  }

  @Override
  public String getDescription() {
    return "Get the value of the given portfolio on the given date.";
  }
}

