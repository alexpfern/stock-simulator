package controller.commands.portfolio;

import controller.commands.APortfolioCommand;
import model.DatedStockModel;
import view.StockView;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Represents the command that prompts the model to rebalance the shares of a portfolio
 * based on user inputs.
 */
public class RebalancePortfolio extends APortfolioCommand  {
  /**
   * Creates a RebalancePortfolio object with the given view and model.
   *
   * @param view the given view
   * @param model the given model
   */
  public RebalancePortfolio(StockView view, DatedStockModel model) {
    super(view, model);
  }

  @Override
  public String run(Scanner sc) {
    String name = super.getPortfolioName(sc);
    LocalDate date = super.getDateInput(sc, "specified");
    Map<String, Double> nameValMap = this.model.portComposition(name, date);
    Map<String, Integer> stockWeightMap = new HashMap<String, Integer>();
    int weight = 0;

    for (String stock : nameValMap.keySet()) {
      write("Desired weight out of 100 for " + stock + ": ");
      try {
        weight = Integer.parseInt(sc.next());
      }
      catch (NumberFormatException e) {
        write("Please enter desires stock weights as an integer.");
      }
      stockWeightMap.put(stock, weight);
    }
    model.rebalance(name, date, stockWeightMap);
    return "Successfully rebalanced portfolio " + name + " on " + date + " with the given weights";
  }

  @Override
  public String getDescription() {
    return "Rebalance the portfolio on the given date to the desired weights.";
  }
}
