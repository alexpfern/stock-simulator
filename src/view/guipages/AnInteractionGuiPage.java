package view.guipages;

import controller.Features;

import javax.swing.JLabel;
import javax.swing.JComboBox;

/**
 * This is an Interaction Gui Page.  It is called that because it has the special capacity
 * to interact with portfolios.  It is the parent class of most of the menus and creates
 * the date/time sliders and portfolio sliders.
 */
public abstract class AnInteractionGuiPage extends AGuiPage implements IActionGuiPage {

  protected final JComboBox<String> portfolios;
  protected final JComboBox<String> year;
  protected final JComboBox<String> month;
  protected final JComboBox<String> day;


  /**
   * This helps construct AnInteractionGuiPage.  It creates many components that are shared
   * across all the AnInteractionGuiPages such as date selectors.
   *
   * @param title represents the title of the window, i.e. "Buy stocks".
   * @param buttonTitle represents the title of the submit button, i.e. "Get composition".
   */
  AnInteractionGuiPage(String title, String buttonTitle) {
    super(title, buttonTitle);

    // making the different sliders
    portfolios = new JComboBox<>();
    month = new JComboBox<>();
    day = new JComboBox<>();
    year = new JComboBox<>();
    int startYear = 2024;

    for (int i = 1; i <= 31; i++) {
      day.addItem(String.format("%02d", i));
    }

    for (int i = 1; i <= 12; i++) {
      month.addItem(String.format("%02d", i));
    }

    for (int i = startYear; i > 1969; i--) {
      year.addItem(String.format("%02d", i));
    }

  }

  protected void drawDateSubmitOutput() {
    this.thisPanel.add(new JLabel("Enter month"));
    this.thisPanel.add(month);
    this.thisPanel.add(new JLabel("Enter day"));
    this.thisPanel.add(day);
    this.thisPanel.add(new JLabel("Enter year"));
    this.thisPanel.add(year);
    this.thisPanel.add(submitButton);
    this.thisPanel.add(output);
  }

  @Override
  public abstract void addActionListenerSubmit(Features feature);

  @Override
  public abstract void updateSelf(String message);

  @Override
  public void addPortfolio(String name) {
    this.portfolios.addItem(name);
  }
}
