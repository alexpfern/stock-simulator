package controller.commands.portfolioCommands;

import controller.commands.APortfolioCommand;
import model.DatedStockModel;
import view.StockView;

import java.time.LocalDate;
import java.util.Scanner;

// VALUE ON DATE

public class ValueOfSharesOnDate extends APortfolioCommand {
  public ValueOfSharesOnDate(StockView view, DatedStockModel model) {
    super(view, model);
  }

  @Override
  public String run(Scanner sc) {
    LocalDate date = super.getDateInput(sc, "specified");
    String portfolioName = super.getPortfolioName(sc);
    String stockTicker = super.getStockTickNameInput(sc);
    int noShares = super.getNoOfStocksInput(sc);
    try {
      this.model.sellShares(portfolioName, stockTicker, noShares, date);
    }
    catch (Exception e) {
      throw new IllegalArgumentException(e.getMessage());
    }
    return "Successfully sold " + stockTicker + " on " + date + " from " + portfolioName;
  }

  @Override
  public String getDescription() {
    return "Get the value of a portfolio's shares on a date.";
  }
}
