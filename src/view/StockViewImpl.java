package view;

import java.io.PrintStream;

/**
 * Represents an implementation of the stock view interface that operates based on a PrintStream.
 */
public class StockViewImpl implements StockView {
  private PrintStream out;

  /**
   * Creates a StockViewImpl object with the given PrintStream as its output.
   *
   * @param out the output of this view
   */
  public StockViewImpl(PrintStream out) {
    this.out = out;
  }

  @Override
  public void printMessage(String message) {
    out.println(message);
  }
}
