package calculator;

/**
 * Symbol is the list of the non number tokens possible in an expression.
 * 
 * @author Zayn Rashid
 *
 */

public enum Symbol {
  LEFT_BRACKET("("), RIGHT_BRACKET(")"), TIMES("*"), DIVIDE("/"), PLUS("+"), MINUS("-"), INVALID(
      "Invalid");

  /**
   * Constructor for symbol.
   * 
   * @param symbol symbol being set in constructor
   */
  private Symbol(String symbol) {
    this.symbol = symbol;
  }

  /**
   * sets symbol to private.
   */
  private String symbol;

  @Override
  public String toString() {
    return this.symbol;
  }
  
  /**
   * Reverse tostring, returns the symbol represented by the string provided. 
   * 
   * @param string represented by string
   * @return symbol
   */
  public static Symbol toSymbol(String string) {
    for (Symbol symbol : Symbol.values()) {
      if (symbol.toString().equals(string)) {
        return symbol;
      }
    }
    return Symbol.INVALID;
  }
}
