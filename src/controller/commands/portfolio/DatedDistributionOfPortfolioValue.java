package controller.commands.portfolio;

import controller.commands.APortfolioCommand;
import model.DatedStockModel;
import view.StockView;

import java.time.LocalDate;
import java.util.Map;
import java.util.Scanner;

/**
 * Represents the command that prompts the model to get the distribution of values of a portfolio
 * based on user inputs.
 */
public class DatedDistributionOfPortfolioValue extends APortfolioCommand {

  /**
   * Creates an DatedDistributionOfPortfolioValue object with the given view and model.
   *
   * @param view the given view
   * @param model the given model
   */
  public DatedDistributionOfPortfolioValue(StockView view, DatedStockModel model) {
    super(view, model);
  }

  @Override
  public String run(Scanner sc) {
    LocalDate date = super.getDateInput(sc, "specified");
    String portfolioName = super.getPortfolioName(sc);
    Map<String, Double> map = this.model.portValueDistribution(portfolioName, date);
    StringBuilder output = new StringBuilder();
    output.append(portfolioName + " had the following value distribution on " + date + ":"
            + System.lineSeparator());
    for (Map.Entry<String, Double> entry : map.entrySet()) {
      output.append(entry.getKey()).append(": ").append(entry.getValue())
              .append(System.lineSeparator());
    }
    return output.toString();
  }

  @Override
  public String getDescription() {
    return "Get the distribution of value of a portfolio on a specific date.";
  }
}
