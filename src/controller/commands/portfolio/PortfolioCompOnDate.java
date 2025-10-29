package controller.commands.portfolio;

import controller.commands.APortfolioCommand;
import model.DatedStockModel;
import view.StockView;

import java.time.LocalDate;
import java.util.Map;
import java.util.Scanner;

/**
 * Represents the command that prompts the model to get the composition of a portfolio
 * based on user inputs.
 */
public class PortfolioCompOnDate extends APortfolioCommand {
  /**
   * Creates a PortfolioCompOnDate object with the given view and model.
   *
   * @param view the given view
   * @param model the given model
   */
  public PortfolioCompOnDate(StockView view, DatedStockModel model) {
    super(view, model);
  }

  @Override
  public String run(Scanner sc) {
    LocalDate date = super.getDateInput(sc, "specified");
    String portfolioName = super.getPortfolioName(sc);
    Map<String, Double> map = this.model.portComposition(portfolioName, date);
    StringBuilder output = new StringBuilder();
    output.append(portfolioName + " had the following composition on " + date + ":"
            + System.lineSeparator());
    for (Map.Entry<String, Double> entry : map.entrySet()) {
      output.append(entry.getKey()).append(": ").append(entry.getValue())
              .append(System.lineSeparator());
    }
    return output.toString();
  }

  @Override
  public String getDescription() {
    return "Get the composition of a portfolio on a certain date.";
  }
}
