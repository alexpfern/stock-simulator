package view.guipages;

import javax.swing.JLabel;

/**
 * This class helps reduce duplicate code for Portfolio value and composition queries.
 * It can draw the appropriate menus, update itself properly, and name the buttons.
 */
public abstract class APortValGuiPage extends AnInteractionGuiPage {

  /**
   * This method helps create an APortValGuiPage object by structuring the name of the
   * buttons / titles and drawing itself.
   *
   * @param compOrVal could be one of two strings: composition or value.  This little word
   *                  helps us abstract the naming of the buttons.
   */
  public APortValGuiPage(String compOrVal) {
    super("Portfolio " + compOrVal, "Get " + compOrVal);
    drawSelf();
  }

  private void drawSelf() {
    this.thisPanel.add(new JLabel("Select a portfolio"));
    this.thisPanel.add(portfolios);
    super.drawDateSubmitOutput();
  }

  @Override
  public void updateSelf(String message) {
    output.setText(message);
    year.setSelectedIndex(0);
    month.setSelectedIndex(0);
    day.setSelectedIndex(0);
    portfolios.setSelectedIndex(0);
  }


}
