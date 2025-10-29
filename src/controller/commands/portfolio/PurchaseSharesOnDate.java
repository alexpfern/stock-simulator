package controller.commands.portfolio;

import controller.commands.APortfolioCommand;
import model.DatedStockModel;
import view.StockView;

import java.time.LocalDate;
import java.util.Scanner;

/**
 * Represents the command that prompts the model to purchase shares in a portfolio
 * based on user inputs.
 */
public class PurchaseSharesOnDate extends APortfolioCommand {
  /**
   * Creates a PurchaseSharesOnDate object with the given view and model.
   *
   * @param view the given view
   * @param model the given model
   */
  public PurchaseSharesOnDate(StockView view, DatedStockModel model) {
    super(view, model);
  }

  @Override
  public String run(Scanner sc) {
    LocalDate date = super.getDateInput(sc, "specified");
    String portfolioName = super.getPortfolioName(sc);
    String stockTicker = super.getStockTickNameInput(sc);
    int noShares = super.getNoOfStocksInput(sc);
    this.model.buyShares(portfolioName, stockTicker, noShares, date);
    return "Successfully purchased " + noShares + " shares of " + stockTicker + " on " + date
            + " for " + portfolioName;
  }

  @Override
  public String getDescription() {
    return "Purchase stocks for a portfolio on a date.";
  }
}
