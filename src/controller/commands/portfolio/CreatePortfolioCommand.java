package controller.commands.portfolio;

import java.util.Scanner;

import controller.commands.AStockCommand;
import model.StockModel;
import view.StockView;

/**
 * A class to represent the CreatePortfolioCommand command object.
 */
public class CreatePortfolioCommand extends AStockCommand {
  private StockModel model;

  /**
   * Creates an CreatePortfolioCommand object with the given view and model.
   *
   * @param view the given view
   * @param model the given model
   */
  public CreatePortfolioCommand(StockView view, StockModel model) {
    super(view);
    this.model = model;
  }

  @Override
  public String run(Scanner sc) {
    String name = this.getPortfolioName(sc);
    model.createPortfolio(name);
    return "Created a portfolio " + name;
  }

  @Override
  public String getDescription() {
    return "Create a portfolio with the given name.";
  }
}

