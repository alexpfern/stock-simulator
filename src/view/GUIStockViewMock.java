package view;

import controller.Features;

/**
 * A mock implementation of the GUIStockView interface for testing.
 */
public class GUIStockViewMock implements GUIStockView {
  private StringBuilder log;

  /**
   * Creates a mock object with the given string builder as its log.
   * @param log the given log
   */
  public GUIStockViewMock(StringBuilder log) {
    this.log = log;
  }

  @Override
  public void updateCP(String message) {
    this.log.append(message + "\n");
  }

  @Override
  public void updateSP(String message) {
    this.log.append(message + "\n");
  }

  @Override
  public void updateLP(String message) {
    this.log.append(message + "\n");
  }

  @Override
  public void updateBS(String message) {
    this.log.append(message + "\n");
  }

  @Override
  public void updateSS(String message) {
    this.log.append(message + "\n");
  }

  @Override
  public void updatePV(String message) {
    this.log.append(message + "\n");
  }

  @Override
  public void updatePC(String message) {
    this.log.append(message + "\n");
  }

  @Override
  public void addPortfolio(String name) {
    this.log.append(name + "\n");
  }

  @Override
  public void addFeatures(Features features) {
    this.log.append("Added features.\n");
  }
}
