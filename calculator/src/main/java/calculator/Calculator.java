package calculator;

/**
 * This method is an interface for RevPolishCalc and StandardCalc.
 * 
 * @author Zayn Rashid
 *
 */
interface Calculator {
  public float evaluate(String what) throws InvalidExpressionException, BadTypeException;

}
