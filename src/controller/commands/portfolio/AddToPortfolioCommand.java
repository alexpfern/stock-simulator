package controller.commands.portfolio;

import java.util.Scanner;

import controller.commands.AStockCommand;
import model.SimpleStockModel;
import view.StockView;

/**
 * A class to represent the AddToPortfolioCommand command object.
 */
public class AddToPortfolioCommand extends AStockCommand {
  private SimpleStockModel model;

  /**
   * Creates an AddToPortfolioCommand object with the given view.
   *
   * @param view the given view.
   */
  public AddToPortfolioCommand(StockView view, SimpleStockModel model) {
    super(view);
    this.model = model;
  }

  @Override
  public String run(Scanner sc) {
    String portfolioName = this.getPortfolioName(sc);
    String stockTicker = this.getStockTickNameInput(sc);
    int stockNumber = this.getNoOfStocksInput(sc);
    model.addToPortfolio(portfolioName, stockTicker, stockNumber);
    return "Added " + stockNumber + " shares of " + stockTicker + " to portfolio " +
            portfolioName;
  }

  @Override
  public String getDescription() {
    return "Add to an existing portfolio.";
  }
}