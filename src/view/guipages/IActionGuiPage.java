package view.guipages;

/**
 * Represents an IGuiPage which specifically requires a selected portfolio to function.
 * Since almost all the functions require a portfolio, almost all the functions need
 * this method; however, there is the notable exception of the command creating/loading
 * the portfolio.
 */
public interface IActionGuiPage extends IGuiPage {

  /**
   * When a portfolio is created, this method is called to each IActionGuiPage object to ensure
   * that the new portfolio is immediately available to select.
   *
   * @param name represents the name of the new portfolio.
   */
  public void addPortfolio(String name);
}
