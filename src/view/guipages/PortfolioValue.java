package view.guipages;

import controller.Features;

/**
 * This class creates the PortfolioValue menu seen on the stock
 * simulator.
 */
public class PortfolioValue extends APortValGuiPage {

  /**
   * This creates a portfolio, calling its super constructor to let it
   * know to use the word "value" in titles.
   */
  public PortfolioValue() {
    super("value");
  }

  @Override
  public void addActionListenerSubmit(Features features) {
    submitButton.addActionListener(evt ->
            features.portfolioValue(String.valueOf(portfolios.getSelectedItem()),
                    String.valueOf(month.getSelectedItem()),
                    String.valueOf(day.getSelectedItem()),
                    String.valueOf(year.getSelectedItem())));
  }




}
