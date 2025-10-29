package controller;

import java.util.Scanner;

import controller.commands.IStockCommand;
import view.StockView;

/**
 * An abstract class for abstracting the common fields (view, scanner, commands) and methods (run,
 * print menu) of the ControllerImpl and DatedControllerImpl classes.
 */
abstract class AController implements Controller {
  private final StockView view;
  private final Scanner sc;
  private final IStockCommand[] commands;

  protected AController(StockView view, Scanner sc, IStockCommand[] commands) {
    this.view = view;
    this.sc = sc;
    this.commands = commands;
  }

  @Override
  public void run() {
    view.printMessage("Welcome to the Stock Simulator!");
    printMenu();

    // takes in the first input to initiate the loop.
    int input = Integer.parseInt(sc.next());
    while (input != 0) {
      try {
        view.printMessage(commands[input - 1].run(this.sc));
      } catch (Exception e) {
        view.printMessage(e.getMessage());
      }
      view.printMessage("");
      printMenu();
      input = Integer.parseInt(sc.next());
    }
    // Say goodbye :(
    view.printMessage("Goodbye! We hope you enjoyed our stock simulator.");
  }

  private void printMenu() {
    view.printMessage("Here are the available options.  Please write the number associated "
            + "with the action you would like to perform, or 0 to quit: ");
    int indx = 0;
    for (IStockCommand command : commands) {
      indx++;
      view.printMessage(indx + ". " + command.getDescription());
    }
  }
}
