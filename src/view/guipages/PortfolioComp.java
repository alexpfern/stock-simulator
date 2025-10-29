package view.guipages;

import controller.Features;

/**
 * This class creates the PortfolioComposition menu seen on the stock
 * simulator.
 */
public class PortfolioComp extends APortValGuiPage {

  /**
   * This creates a portfolio, calling its super constructor to let it
   * know to use the word "composition" in titles.
   */
  public PortfolioComp() {
    super("composition");
  }

  @Override
  public void addActionListenerSubmit(Features features) {
    submitButton.addActionListener(evt ->
            features.portfolioComposition(String.valueOf(portfolios.getSelectedItem()),
                    String.valueOf(month.getSelectedItem()),
                    String.valueOf(day.getSelectedItem()),
                    String.valueOf(year.getSelectedItem())));
  }
}
