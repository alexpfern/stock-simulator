package controller;

import java.util.Scanner;

import controller.commands.portfolio.AddToPortfolioCommand;
import controller.commands.portfolio.CreatePortfolioCommand;
import controller.commands.stock.GainOrLossCommand;
import controller.commands.IStockCommand;
import controller.commands.portfolio.PortfolioValueCommand;
import controller.commands.stock.XDayCrossoverList;
import controller.commands.stock.XDayMovingAverage;
import model.SimpleStockModel;
import view.StockView;

/**
 * This class represents a controller for the stock application with a view, a model, a scanner,
 * and an array containing the available commands.
 */
public class ControllerImpl extends AController {
  /**
   * Creates a ControllerImpl object with the given model and view.
   *
   * @param model the model to which the controller will pass inputs
   * @param view the view to which the controller will pass outputs
   * @param input the user inputs
   */
  public ControllerImpl(SimpleStockModel model, StockView view, Readable input) {
    super(view, new Scanner(input), new IStockCommand[]{
        new GainOrLossCommand(view, model),
        new XDayCrossoverList(view, model),
        new XDayMovingAverage(view, model),
        new PortfolioValueCommand(view, model),
        new AddToPortfolioCommand(view, model),
        new CreatePortfolioCommand(view, model)});
  }
}
