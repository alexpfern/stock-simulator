package view.guipages;

import controller.Features;

import javax.swing.JTextField;
import javax.swing.JLabel;

/**
 * This class helps remove duplicate code for the buying and selling of stocks.
 * It can update itself, draw the appropriate menu, and helps structure the name of the titles
 * and buttons in the constructor.
 */
public abstract class ASaleGuiPage extends AnInteractionGuiPage {

  protected final JTextField stockTicker;
  protected final JTextField shares;
  private final String buyOrSell;

  /**
   * This helps construct ASaleGuiPage objects.  It creates the naming conventions for the uttons
   * and labels, sets the stockTicker and shares fields, and draws itself.
   *
   * @param buyOrSell is a string that can either be "Buy" or "Sell", depending on which subclass
   *                  is using it.
   */
  public ASaleGuiPage(String buyOrSell) {
    super(buyOrSell + " Stock", buyOrSell + " stock");
    this.buyOrSell = buyOrSell;
    this.stockTicker = new JTextField(5);
    this.shares = new JTextField(5);
    drawSelf();
  }

  private void drawSelf() {
    this.thisPanel.add(new JLabel("Select a portfolio"));
    this.thisPanel.add(portfolios);
    this.thisPanel.add(new JLabel("Enter a stock ticker"));
    this.thisPanel.add(stockTicker);
    this.thisPanel.add(new JLabel("Enter the number of shares to "
            + buyOrSell.toLowerCase()));
    this.thisPanel.add(shares);
    super.drawDateSubmitOutput();
  }

  @Override
  public abstract void addActionListenerSubmit(Features features);

  @Override
  public void updateSelf(String message) {
    output.setText(message);
    stockTicker.setText("");
    shares.setText("");
    month.setSelectedIndex(0);
    day.setSelectedIndex(0);
    year.setSelectedIndex(0);
    portfolios.setSelectedIndex(0);
  }
}
