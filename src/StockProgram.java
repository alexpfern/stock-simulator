import java.io.InputStreamReader;

import controller.Controller;
import controller.DatedControllerImpl;
import controller.Features;
import controller.GUIController;
import model.DatedStockModel;
import model.DatedStockModelImpl;
import view.GUIStockViewImpl;
import view.StockView;
import view.StockViewImpl;

/**
 * This class is the main class in which our stock program can be run.
 */
public class StockProgram {
  /**
   * The main method that executes the stock program.
   *
   * @param args the user commands
   */
  public static void main(String[] args) {
    if (args.length == 0) {
      GUIStockViewImpl stockView = new GUIStockViewImpl();
      DatedStockModel model = new DatedStockModelImpl();
      Features controller = new GUIController(model);
      controller.setView(stockView);
      stockView.setVisible(true);
    }
    else if (args[0].equals("-text")) {
      DatedStockModel model = new DatedStockModelImpl();
      StockView view = new StockViewImpl(System.out);
      Controller c = new DatedControllerImpl(model, view, new InputStreamReader(System.in));

      c.run();
    }
    else {
      System.out.println("This program does not work with the given command.");
      System.exit(0);
    }
  }
}
