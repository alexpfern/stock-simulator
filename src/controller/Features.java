package controller;

import view.GUIStockView;

/**
 * An interface representing the features of the stock simulator GUI, where each method takes in
 * the necessary inputs to perform tasks in the model.
 */
public interface Features {
  /**
   * Creates a portfolio in the model with the given name, so long as no portfolio already has this
   * name.
   *
   * @param name the name of the portfolio
   */
  public void createPortfolio(String name);

  /**
   * Buys the given number of shares of the given stock in the given portfolio on the given date.
   *
   * @param port the portfolio in which to buy stocks
   * @param stock the stock to buy shares of
   * @param shares the number of shares to buy
   * @param month the month on which to buy
   * @param day the day on which to buy
   * @param year the year on which to buy
   */
  public void buyStocks(String port, String stock, String shares, String month, String day,
                        String year);

  /**
   * Sells the given number of shares of the given stock from the given portfolio on the given date.
   *
   * @param port the portfolio from which to sell stocks
   * @param stock the stock to sell shares of
   * @param shares the number of shares to sell
   * @param month the month on which to sell
   * @param day the day on which to sell
   * @param year the year on which to sell
   */
  public void sellStocks(String port, String stock, String shares, String month, String day,
                        String year);

  /**
   * Saves the portfolio with the given name as a readable text file at the given directory in a
   * format unique to this stock simulator.
   *
   * @param name the name of the portfolio to be saved
   * @param directory the absolute path of the directory at which to save this text file
   */
  public void savePortfolio(String name, String directory);

  /**
   * Loads the portfolio from the file at the given path, assuming this file is in the proper
   * format.
   *
   * @param path the absolute path of the intended file
   */
  public void loadPortfolio(String path);

  /**
   * Gets the value of the given portfolio on the given date.
   *
   * @param name the name of the portfolio
   * @param month the month of the date
   * @param day the day of the date
   * @param year the year of the date
   */
  public void portfolioValue(String name, String month, String day, String year);

  /**
   * Gets the composition of the given portfolio on the given date.
   *
   * @param name the name of the portfolio
   * @param month the month of the date
   * @param day the day of the date
   * @param year the year of the date
   */
  public void portfolioComposition(String name, String month, String day, String year);

  /**
   * Connects the view and controller for communication between the two.
   *
   * @param view the given view
   */
  public void setView(GUIStockView view);
}
