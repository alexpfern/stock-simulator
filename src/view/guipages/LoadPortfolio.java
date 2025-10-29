package view.guipages;

import controller.Features;

/**
 * This class is responsible for the LoadPortfolio menu in the stock simulator.
 */
public class LoadPortfolio extends AnEntryField {

  /**
   * This constructs a LoadPortfolio object, setting the labels and names.
   */
  public LoadPortfolio() {
    super("Load Portfolio", "Load Portfolio", "Enter the absolute path of the file");
  }

  @Override
  public void addActionListenerSubmit(Features features) {
    submitButton.addActionListener(evt ->
            features.loadPortfolio(field.getText()));
  }
}
