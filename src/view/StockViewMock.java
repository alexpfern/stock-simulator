package view;

/**
 * A mock class of the stock view interface for testing interactions with the controller.
 */
public class StockViewMock implements StockView {
  private final StringBuilder log;

  /**
   * Creates a new stock view mock object containing the given log.
   *
   * @param log a log for storing what is passed to the mock
   */
  public StockViewMock(StringBuilder log) {
    this.log = log;
  }

  @Override
  public void printMessage(String message) {
    log.append(message);
    log.append(System.lineSeparator());
  }
}
