package controller.commands.portfolio;

import controller.commands.APortfolioCommand;
import model.DatedStockModel;
import view.StockView;

import java.util.Scanner;

/**
 * Represents the command that prompts the model to save a portfolio as a text-based file
 * based on user inputs.
 */
public class PersistPortfolio extends APortfolioCommand {
  /**
   * Creates an PersistPortfolio object with the given view and model.
   *
   * @param view the given view
   * @param model the given model
   */
  public PersistPortfolio(StockView view, DatedStockModel model) {
    super(view, model);
  }

  @Override
  public String run(Scanner sc) {
    String name = super.getPortfolioName(sc);
    write("Please enter the absolute directory in which you would like to save this file");
    String path = sc.next();
    model.savePortfolio(name, path);
    return "Successfully saved portfolio " + name;
  }

  @Override
  public String getDescription() {
    return "Persist a portfolio to memory so that it may live in the files.";
  }
}
