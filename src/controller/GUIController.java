package controller;

import java.time.LocalDate;
import java.util.Map;

import model.DatedStockModel;
import view.GUIStockView;

/**
 * A class representing the controller for a stock simulator that contains a reference to an object
 * of DatedStockModel as well as an object of GUIStockView. This class implements the Features
 * interface, allowing for its features to be used as action listeners within the view.
 */
public class GUIController implements Features {
  private DatedStockModel model;
  private GUIStockView view;

  /**
   * Creates a new GUIController object with the given model.
   * @param model the given model
   */
  public GUIController(DatedStockModel model) {
    this.throwErrIfNull(model);
    this.model = model;
  }

  @Override
  public void setView(GUIStockView view) {
    this.throwErrIfNull(view);
    this.view = view;
    view.addFeatures(this);
  }

  @Override
  public void createPortfolio(String name) {
    try {
      this.throwErrIfNull(name);
      model.createPortfolio(name);
      view.addPortfolio(name);
      view.updateCP("Successfully created portfolio with name " + name);
    }
    catch (Exception e) {
      view.updateCP(e.getMessage());
    }
  }

  @Override
  public void buyStocks(String port, String stock, String shares, String month, String day,
                        String year) {
    try {
      this.throwErrIfNull(port, stock, shares, month, day, year);
      int sharesInt;
      try {
        sharesInt = Integer.parseInt(shares);
      }
      catch (NumberFormatException e) {
        throw new IllegalArgumentException("Please enter a valid integer in the shares field");
      }
      LocalDate date = LocalDate.parse(year + "-" + month + "-" + day);
      model.buyShares(port, stock, sharesInt, date);
      view.updateBS("Successfully purchased " + sharesInt + " shares of " + stock + " for portfolio"
              + " " + port + " on " + date);
    }
    catch (Exception e) {
      view.updateBS(e.getMessage());
    }
  }

  @Override
  public void sellStocks(String port, String stock, String shares, String month, String day,
                         String year) {
    try {
      this.throwErrIfNull(port, stock, shares, month, day, year);
      double sharesDouble;
      try {
        sharesDouble = Double.parseDouble(shares);
      }
      catch (NumberFormatException e) {
        throw new IllegalArgumentException("Please enter a valid number in the shares field");
      }
      LocalDate date = LocalDate.parse(year + "-" + month + "-" + day);
      model.sellShares(port, stock, sharesDouble, date);
      view.updateSS("Successfully sold " + sharesDouble + " shares of " + stock + " from portfolio "
              + port + " on " + date);
    }
    catch (Exception e) {
      view.updateSS(e.getMessage());
    }
  }

  @Override
  public void loadPortfolio(String path) {
    try {
      this.throwErrIfNull(path);
      String name = model.loadPortfolio(path);
      view.addPortfolio(name);
      view.updateLP("Successfully loaded portfolio from given path");
    }
    catch (Exception e) {
      view.updateLP(e.getMessage());
    }
  }

  @Override
  public void savePortfolio(String name, String directory) {
    try {
      this.throwErrIfNull(name, directory);
      model.savePortfolio(name, directory);
      view.updateSP("Successfully saved portfolio " + name);
    }
    catch (Exception e) {
      view.updateSP(e.getMessage());
    }
  }

  @Override
  public void portfolioValue(String name, String month, String day, String year) {
    try {
      this.throwErrIfNull(name, month, day, year);
      LocalDate date = LocalDate.parse(year + "-" + month + "-" + day);
      double value = model.portfolioValue(name, date);
      view.updatePV("The value of " + name + " on " + date + " was $" + String.format("%.2f",
              value));
    }
    catch (Exception e) {
      view.updatePV(e.getMessage());
    }
  }

  @Override
  public void portfolioComposition(String name, String month, String day, String year) {
    try {
      this.throwErrIfNull(name, month, day, year);
      LocalDate date = LocalDate.parse(year + "-" + month + "-" + day);
      Map<String, Double> comp = model.portComposition(name, date);
      StringBuilder message = new StringBuilder();
      message.append("<HTML>The composition of " + name + " on " + date + " was:<BR>");
      for (Map.Entry<String, Double> entry : comp.entrySet()) {
        message.append(entry.getKey() + ": " + entry.getValue() + "<BR>");
      }
      message.append("</HTML>");
      view.updatePC(message.toString());
    }
    catch (Exception e) {
      view.updatePC(e.getMessage());
    }
  }

  private void throwErrIfNull(Object ... o) {
    for (Object o1 : o) {
      if (o1 == null) {
        throw new IllegalArgumentException("Arguments passed in cannot be null.");
      }
    }
  }
}