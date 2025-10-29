package view.guipages;

import controller.Features;


/**
 * This class is responsible for creating the CreatePortfolio menu.
 */
public class CreatePortfolio extends AnEntryField {


  /**
   * This creates a portfolio, letting the superclass know to use CreatePortfolio in the
   * title of certain buttons and declaring some fields.
   */
  public CreatePortfolio() {
    super("Create portfolio", "Create portfolio", "Enter desired portfolio name");
  }

  @Override
  public void addActionListenerSubmit(Features features) {
    submitButton.addActionListener(evt ->
            features.createPortfolio(field.getText()));
  }
}
