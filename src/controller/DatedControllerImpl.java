package controller;

import controller.commands.IStockCommand;
import controller.commands.portfolio.CreatePortfolioCommand;
import controller.commands.portfolio.DatedDistributionOfPortfolioValue;
import controller.commands.portfolio.PerformanceGraphOverTime;
import controller.commands.portfolio.PersistPortfolio;
import controller.commands.portfolio.PortfolioCompOnDate;
import controller.commands.portfolio.PortfolioValueCommand;
import controller.commands.portfolio.PurchaseSharesOnDate;
import controller.commands.portfolio.RebalancePortfolio;
import controller.commands.portfolio.SellSharesOnDate;
import controller.commands.stock.GainOrLossCommand;
import controller.commands.stock.XDayCrossoverList;
import controller.commands.stock.XDayMovingAverage;
import controller.commands.portfolio.LoadPortfolio;
import model.DatedStockModel;
import view.StockView;

import java.util.Scanner;

/**
 * This class represents a controller for the dated stock application with a view, a model, a
 * scanner, and an array containing the available commands.
 */
public class DatedControllerImpl extends AController {
  /**
   * Creates a new DatedControllerImpl object with the given model, view, and input.
   *
   * @param model the given model
   * @param view the given view
   * @param input the given input
   */
  public DatedControllerImpl(DatedStockModel model, StockView view, Readable input) {
    super(view, new Scanner(input),
            new IStockCommand[]{
                new CreatePortfolioCommand(view, model),
                new PurchaseSharesOnDate(view, model),
                new SellSharesOnDate(view, model),
                new PortfolioValueCommand(view, model),
                new RebalancePortfolio(view, model),
                new PortfolioCompOnDate(view, model),
                new DatedDistributionOfPortfolioValue(view, model),
                new PerformanceGraphOverTime(view, model),
                new PersistPortfolio(view, model),
                new LoadPortfolio(view, model),
                new GainOrLossCommand(view, model),
                new XDayCrossoverList(view, model),
                new XDayMovingAverage(view, model),
            });
  }
}
