package model;

import java.time.LocalDate;

/**
 * This represents a stock portfolio object.  A stock portfolio is a group of shares across one or
 * more stocks owned by an individual.
 */
public interface Portfolio {

  /**
   * Computes and returns the total dollar value of the portfolio on a given date.
   *
   * @param dateOfInquiry represents the date for which the model should calculate the
   *                      price of the portfolio.
   * @return the price that the portfolio is worth on a given Date.
   */
  public double getTotalPrice(LocalDate dateOfInquiry);
}
