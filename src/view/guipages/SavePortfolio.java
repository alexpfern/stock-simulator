package view.guipages;

import controller.Features;

import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 * This class is responsible for the LoadPortfolio panel in the stock simulator.
 */
public class SavePortfolio extends AnInteractionGuiPage {

  protected final JTextField absoluteDirectory;

  /**
   * This constructs a SavePortfolio object, setting the labels and names.
   */
  public SavePortfolio() {
    super("Save Portfolio", "Save Portfolio");
    this.absoluteDirectory = new JTextField();
    this.drawSelf();
  }

  private void drawSelf() {
    thisPanel.add(new JLabel("Select a portfolio"));
    thisPanel.add(portfolios);
    thisPanel.add(new JLabel("Enter the absolute directory for saving"));
    thisPanel.add(absoluteDirectory);
    thisPanel.add(submitButton);
    thisPanel.add(output);
  }

  @Override
  public void addActionListenerSubmit(Features feature) {
    submitButton.addActionListener(evt ->
            feature.savePortfolio(String.valueOf(portfolios.getSelectedItem()),
                    absoluteDirectory.getText()));
  }

  @Override
  public void updateSelf(String message) {
    output.setText(message);
    portfolios.setSelectedIndex(0);
    absoluteDirectory.setText("");
  }
}
