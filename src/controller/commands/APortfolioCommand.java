package controller.commands;

import model.DatedStockModel;
import view.StockView;

/**
 * An abstract class for the commands involving portfolios.
 */
public abstract class APortfolioCommand extends AStockCommand {
  protected DatedStockModel model;

  /**
   * Creates an APortfolioCommand object with the given view.
   *
   * @param view the given view=
   */
  public APortfolioCommand(StockView view) {
    super(view);
  }

  /**
   * Creates an APortfolioCommand object with the given view and model.
   *
   * @param view the given view
   * @param model the given model
   */
  public APortfolioCommand(StockView view, DatedStockModel model) {
    super(view);
    this.model = model;
  }

}
