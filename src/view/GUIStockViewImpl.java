package view;

import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import controller.Features;
import view.guipages.IActionGuiPage;
import view.guipages.IGuiPage;
import view.guipages.CreatePortfolio;
import view.guipages.BuyStock;
import view.guipages.SellStock;
import view.guipages.SavePortfolio;
import view.guipages.LoadPortfolio;
import view.guipages.PortfolioComp;
import view.guipages.PortfolioValue;




/**
 * A class for implementing a graphical user interface to represent the stock simulator.
 */
public class GUIStockViewImpl extends JFrame implements GUIStockView {
  private final IActionGuiPage buyStock;
  private final IActionGuiPage sellStock;
  private final IActionGuiPage portfolioComposition;
  private final IActionGuiPage portfolioValue;
  private final IActionGuiPage savePortfolio;
  private final IGuiPage createPortfolio;
  private final IGuiPage loadPortfolio;


  /**
   * Creates a new GUIStockViewImpl with the default starting screen.
   */
  public GUIStockViewImpl() {
    super();
    setTitle("Stock Simulator");
    setSize(500, 400);


    JPanel mainPanel = new JPanel();
    mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.X_AXIS));
    JScrollPane mainScrollPane = new JScrollPane(mainPanel);
    add(mainScrollPane);

    JPanel stackPanel = new JPanel();
    stackPanel.setLayout(new BoxLayout(stackPanel, BoxLayout.PAGE_AXIS));

    this.createPortfolio = new CreatePortfolio();
    stackPanel.add(createPortfolio.returnPanel());

    this.savePortfolio = new SavePortfolio();
    stackPanel.add(savePortfolio.returnPanel());

    this.loadPortfolio = new LoadPortfolio();
    stackPanel.add(loadPortfolio.returnPanel());

    mainPanel.add(stackPanel);

    this.buyStock = new BuyStock();
    mainPanel.add(buyStock.returnPanel());

    this.sellStock = new SellStock();
    mainPanel.add(sellStock.returnPanel());

    this.portfolioComposition = new PortfolioComp();
    mainPanel.add(portfolioComposition.returnPanel());

    this.portfolioValue = new PortfolioValue();
    mainPanel.add(portfolioValue.returnPanel());

    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    pack();
  }

  @Override
  public void addFeatures(Features features) {

    savePortfolio.addActionListenerSubmit(features);
    createPortfolio.addActionListenerSubmit(features);
    loadPortfolio.addActionListenerSubmit(features);
    buyStock.addActionListenerSubmit(features);
    sellStock.addActionListenerSubmit(features);
    portfolioValue.addActionListenerSubmit(features);
    portfolioComposition.addActionListenerSubmit(features);
  }

  @Override
  public void addPortfolio(String name) {
    savePortfolio.addPortfolio(name);
    portfolioValue.addPortfolio(name);
    portfolioComposition.addPortfolio(name);
    buyStock.addPortfolio(name);
    sellStock.addPortfolio(name);
  }

  @Override
  public void updateCP(String message) {
    createPortfolio.updateSelf(message);
    pack();
  }

  @Override
  public void updateBS(String message) {
    buyStock.updateSelf(message);
    pack();
  }

  @Override
  public void updateSS(String message) {
    sellStock.updateSelf(message);
    pack();
  }

  @Override
  public void updateLP(String message) {
    loadPortfolio.updateSelf(message);
    pack();
  }

  @Override
  public void updateSP(String message) {
    savePortfolio.updateSelf(message);
    pack();
  }

  @Override
  public void updatePC(String message) {
    portfolioComposition.updateSelf(message);
    pack();
  }

  @Override
  public void updatePV(String message) {
    portfolioValue.updateSelf(message);
    pack();
  }
}
