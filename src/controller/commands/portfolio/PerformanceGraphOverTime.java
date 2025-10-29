package controller.commands.portfolio;

import controller.commands.APortfolioCommand;
import model.DatedStockModel;
import view.StockView;

import java.time.LocalDate;
import java.util.Scanner;

/**
 * Represents the command that prompts the model to create a bar graph of a portfolio's performance
 * based on user inputs.
 */
public class PerformanceGraphOverTime extends APortfolioCommand {
  /**
   * Creates a PerformanceGraphOverTime object with the given view and model.
   *
   * @param view the given view
   * @param model the given model
   */
  public PerformanceGraphOverTime(StockView view, DatedStockModel model) {
    super(view, model);
  }

  @Override
  public String run(Scanner sc) {
    String name = super.getPortfolioName(sc);
    LocalDate start = super.getDateInput(sc, "start");
    LocalDate end = super.getDateInput(sc, "end");
    return this.model.buildBarChart(name, start, end);
  }

  @Override
  public String getDescription() {
    return "Get the performance of the graph over time as a bar chart.";
  }
}
