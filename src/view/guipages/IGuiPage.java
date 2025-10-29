package view.guipages;

import controller.Features;

import javax.swing.JPanel;

/**
 * Represents an IGuiPage, which can be made in the StockView and is a little
 * panel menu with options, outputs, and interactions.
 */
public interface IGuiPage {
  /**
   * Returns the JPanel made in the page class, with all the buttons, labels etc.
   * put in.
   *
   * @return JPanel with all the graphical elements included.
   */
  public JPanel returnPanel();

  /**
   * Updates all the fields to be in the correct state after form submission;
   * this means that the textFields/buttons/menus will all be set to their default
   * states, and the answer field will be changed to the correct output response.
   *
   * @param message represents the message to put in the answer/output field.
   */
  public void updateSelf(String message);

  /**
   * Allows the page to add an actionListener to its submit button, allowing for it
   * to use the model's computation and change features of the page.
   *
   * @param features represents the object with access to the methods that would
   *                 be used by the actionHandler in the case of an event.
   */
  public void addActionListenerSubmit(Features features);
}
