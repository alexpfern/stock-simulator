package view.guipages;

import javax.swing.JTextField;
import javax.swing.JLabel;

/**
 * This represents the load and create menus in the stock files.  It is responsible
 * for housing only one text field, button, etc.
 */
public abstract class AnEntryField extends AGuiPage {

  protected JTextField field;

  /**
   * Creates a new entry field with the given title, button and label.
   */
  public AnEntryField(String title, String button, String label) {
    super(title, button);
    field = new JTextField(10);
    this.drawSelf(label);
  }


  private void drawSelf(String label) {
    thisPanel.add(new JLabel(label));
    thisPanel.add(field);
    thisPanel.add(submitButton);
    thisPanel.add(output);
  }

  @Override
  public void updateSelf(String message) {
    output.setText(message);
    field.setText("");
  }


}
