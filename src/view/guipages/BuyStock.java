package view.guipages;

import controller.Features;

/**
 * This class defines the menu on the page responsible for buying stocks
 * for your portfolio.
 */
public class BuyStock extends ASaleGuiPage {

  /**
   * This calls the super constructor and informs it that some names should include "buy".
   */
  public BuyStock() {
    super("Buy");
  }

  @Override
  public void addActionListenerSubmit(Features features) {
    submitButton.addActionListener(evt ->
            features.buyStocks(String.valueOf(portfolios.getSelectedItem()),
                    stockTicker.getText(),
                    shares.getText(),
                    String.valueOf(month.getSelectedItem()),
                    String.valueOf(day.getSelectedItem()),
                    String.valueOf(year.getSelectedItem())));
  }
}
