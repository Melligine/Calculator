package calculator;

/**
 * This class is an implementation of the Calculator interface and uses a shunting yard algorithm 
 * to convert infix to reverse polish which is then calculated by RevPolishCalc.
 * 
 * @author Zayn Rashid
 *
 */
public class StandardCalc implements Calculator {

  public OpStack values = new OpStack();
  public RevPolishCalc rpCalc = new RevPolishCalc();
  public char ch = ' ';
  
  /**
   * This method sets the precedence of each operator and is used to see
   * what operation the calculator should do first.
   * @param ch is the the operator being checked.
   * @return The precedence of operator.
   */
  public int getPrecedence(String ch) {
    if (ch == "+" || ch == "-") {
      return 1;
    }  else if (ch == "*" || ch == "/") {
      return 2;
    }  else {
      return 0;
    }
  }
  
  /**
   * This checks if the operator given is actually an operator.
   * @param ch is the operator being checked.
   * @return True if it is an operator and False if it is not.
   */
  public boolean operatorCheck(String ch) {
    if (ch == "+" || ch == "-" || ch == "/" || ch == "*") {
      return true;
    } else {
      return false;
    }
  }
  
  /**
   * Converts an Infix expression to reverse polish.
   * @return the fully evaluated equation that had been converted to reverse polish.
   * @throws InvalidExpressionException when the expression is invalid.
   * @throws BadTypeException when the wrong type is used.
   */
  public float evaluate(String what) throws InvalidExpressionException, BadTypeException {

    String operators = ("+-*/");
    String[] expression = what.split(" ");
    StringBuilder string = new StringBuilder();
    
    if (what.contains("/ 0")) {
      throw new InvalidExpressionException("Invalid Expression, you cannot divide by 0.");
    } else if (expression.length < 3) {
      throw new InvalidExpressionException("Invalid Expression, not long enough.");
    }
    
    for (String number : expression) {
      Symbol symbol = Symbol.toSymbol(number);
      
      if (number.matches("[0-9]+")) {
        string.append(number).append(" ");
      } else if (operators.contains(number)) {
        values.push(symbol);
      } else if (number.equals("(")) {
        values.push(symbol); 
      } else if (number.equals(")")) {
        while (!values.isEmpty() && !values.top().equals(Symbol.LEFT_BRACKET)) {
          string.append(values.pop()).append(" ");
        }
        values.pop();
      } else {
        while (!values.isEmpty() && getPrecedence(number) <= getPrecedence(values.top().toString()) 
            && operatorCheck(number)) {
          string.append(values.pop()).append(" ");
        }
        values.push(symbol);
      }
    }
    while (!values.isEmpty()) {
      string.append(values.pop()).append(" ");
    }
    string.deleteCharAt(string.length() - 1);
    return rpCalc.evaluate(string.toString());
  } 

}