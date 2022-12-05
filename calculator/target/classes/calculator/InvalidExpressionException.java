package calculator;

/**
 * Custom exception called InvalidExpressionException.
 * 
 * @author Zayn Rashid
 *
 */
public class InvalidExpressionException extends Exception {
  private static final long serialVersionUID = 1L;

  /**
   * custom errorMessage extends InvalidExpressionException.
   * 
   * @param errorMessage     errorMessage for InvalidExpressionException
   */
  public InvalidExpressionException(String errorMessage) {
    super(errorMessage);
  }
}