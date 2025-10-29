package controller.commands.portfolio;

import controller.commands.APortfolioCommand;
import model.DatedStockModel;
import view.StockView;

import java.util.Scanner;

/**
 * Represents the command that prompts the model to load a portfolio from a saved file
 * based on user inputs.
 */
public class LoadPortfolio extends APortfolioCommand {
  /**
   * Creates an LoadPortfolio object with the given view and model.
   *
   * @param view the given view
   * @param model the given model
   */
  public LoadPortfolio(StockView view, DatedStockModel model) {
    super(view, model);
  }

  @Override
  public String run(Scanner sc) {
    write("Please enter the absolute path of the file you wish to load");
    String path = sc.next();
    String name = model.loadPortfolio(path);
    return "Successfully loaded portfolio " + name + " from given file";
  }

  @Override
  public String getDescription() {
    return "Load a portfolio from a given absolute file path.";
  }
}