package calculator;

/**
 * This class is able to evaluate both infix and reverse polish expressions sent and therefore can
 * be integrated with the user interfaces.
 * 
 * @author Zayn Rashid
 *
 */

public class CalcModel {
  public RevPolishCalc revPolishCalc = new RevPolishCalc();
  public StandardCalc standardCalc = new StandardCalc();

  /**
   * Evaluates the expression of either RevPolishCalc or StandardCalc depending on which one is
   * being used.
   * 
   * @param what is the output of the expression.
   * @return the evaluated expression of either standard or reverse polish.
   */
  public float evaluate(String what, boolean infix)
      throws InvalidExpressionException, BadTypeException {
    if (infix) {
      return standardCalc.evaluate(what);
    } else {
      return revPolishCalc.evaluate(what);
    }

  }
}
