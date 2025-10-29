package view;

import controller.Features;

/**
 * An interface containing the methods for a GUI-based view of the stock simulator.
 */
public interface GUIStockView {
  /**
   * Resets all the graphics related to creating a portfolio and displays the given message.
   *
   * @param message a message indicating the success or failure of creating a portfolio
   */
  public void updateCP(String message);

  /**
   * Resets all the graphics related to saving a portfolio and displays the given message.
   *
   * @param message a message indicating the success or failure of saving a portfolio
   */
  public void updateSP(String message);

  /**
   * Resets all the graphics related to loading a portfolio and displays the given message.
   *
   * @param message a message indicating the success or failure of loading a portfolio
   */
  public void updateLP(String message);

  /**
   * Resets all the graphics related to buying stock and displays the given message.
   *
   * @param message a message indicating the success or failure of buying stock
   */
  public void updateBS(String message);

  /**
   * Resets all the graphics related to selling stock and displays the given message.
   *
   * @param message a message indicating the success or failure of selling stock
   */
  public void updateSS(String message);

  /**
   * Resets all the graphics related to getting portfolio value and displays the given
   * message.
   *
   * @param message a message representing the calculated value or otherwise a message
   *                indicating a failure to retrieve the value
   */
  public void updatePV(String message);

  /**
   * Resets all the graphics related to getting portfolio composition and displays the given
   * message.
   *
   * @param message a message representing the calculated portfolio composition or otherwise a
   *                message indicating a failure to retrieve the portfolio composition
   */
  public void updatePC(String message);

  /**
   * Adds this portfolio name to the listed portfolio options.
   *
   * @param name the name of the portfolio
   */
  public void addPortfolio(String name);

  /**
   * Adds the features of this Features object to the respective buttons in the view.
   *
   * @param features an object containing the features for the stock simulator
   */
  public void addFeatures(Features features);
}
