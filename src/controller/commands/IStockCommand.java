package controller.commands;

import java.util.Scanner;

/**
 * Represents a command that can be called on the model, for example, X-Day
 * Crossover is an IStockCommand.  Any action you can ask the controller for can
 * be an IStockCommand.
 */
public interface IStockCommand {

  /**
   * This runs the IStockCommand object, performing all the calls to the model and
   * getting its result as a String object.  This function will do wildly different
   * things in different function objects.
   *
   * @param sc    represents the scanner object used to take in inputs.
   * @return a String containing the results of the execution.
   */
  public String run(Scanner sc);

  /**
   * This returns a description of the function object as a String, to be used in the
   * menu.  It helps promote the segregation between command objects and the controller
   *
   * @return the description of the function as a String.
   */
  public String getDescription();

}
