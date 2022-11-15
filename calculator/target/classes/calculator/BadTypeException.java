package calculator;

/**
 * Custom exception called BadTypeException to throw so a custom string is returned.
 * 
 * @author Zayn Rashid
 *
 */
public class BadTypeException extends Exception {
  private static final long serialVersionUID = 1L;
  
  /**
   * custom errorMessage extends BadTypeException.
   * 
   * @param errorMessage     errorMessage for BadTypeException
   */
  public BadTypeException(String errorMessage) {
    super(errorMessage);
  }
}