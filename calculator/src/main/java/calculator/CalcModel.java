package calculator;

/**
 * This class is able to evaluate both infix and reverse polish expressions
 * sent and therefore can be integrated with the user interfaces.
 * 
 * @author Zayn Rashid
 *
 */

public class CalcModel {
  public RevPolishCalc revPolishCalc = new RevPolishCalc();
  public StandardCalc standardCalc = new StandardCalc();
  
  /**
   * Evaluates the expression of either RevPolishCalc or StandardCalc depending
   * on which one is being used.
   */
  public float evaluate(String what) throws InvalidExpressionException, BadTypeException {
    return 0;
  }
}