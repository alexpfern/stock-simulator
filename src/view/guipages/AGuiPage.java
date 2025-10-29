package view.guipages;

import controller.Features;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;

/**
 * Welcome to the first layer of abstract classes.  This is the AGuiPage,
 * which has a panel, submitButton, and output.  There are no entry fields; those
 * are all implemented in subclasses.  This represents a very basic window.
 */
public abstract class AGuiPage implements IGuiPage {
  protected final JPanel thisPanel;
  protected final JButton submitButton;
  protected final JLabel output;


  /**
   * This creates an AGuiPage object, creates the JPanel and JLabel, and sets
   * the border and layout.
   *
   * @param title represents the title of the window.
   * @param buttonTitle represents the title of the submit button.
   */
  AGuiPage(String title, String buttonTitle) {
    this.thisPanel = new JPanel();
    this.output = new JLabel();
    this.submitButton = new JButton(buttonTitle);
    thisPanel.setBorder(BorderFactory.createTitledBorder(title));
    thisPanel.setLayout(new BoxLayout(thisPanel, BoxLayout.PAGE_AXIS));
  }

  @Override
  public JPanel returnPanel() {
    return this.thisPanel;
  }

  @Override
  public abstract void updateSelf(String message);


  @Override
  public abstract void addActionListenerSubmit(Features features);
}
