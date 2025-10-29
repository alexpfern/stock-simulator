package view.guipages;

import controller.Features;

/**
 * This class defines the menu on the page responsible for selling stocks
 * for your portfolio.
 */
public class SellStock extends ASaleGuiPage {


  /**
   * This calls the super constructor and informs it that some names should include "sell".
   */
  public SellStock() {
    super("Sell");
  }

  @Override
  public void addActionListenerSubmit(Features features) {
    submitButton.addActionListener(evt ->
            features.sellStocks(String.valueOf(portfolios.getSelectedItem()),
                    stockTicker.getText(),
                    shares.getText(),
                    String.valueOf(month.getSelectedItem()),
                    String.valueOf(day.getSelectedItem()),
                    String.valueOf(year.getSelectedItem())));
  }



}
