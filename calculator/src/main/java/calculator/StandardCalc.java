package calculator;

/**
 * This class is an implementation of the Calculator interface and uses a shunting yard algorithm to
 * convert infix to reverse polish which is then calculated by RevPolishCalc.
 * 
 * @author Zayn Rashid
 *
 */
public class StandardCalc implements Calculator {

  public OpStack values = new OpStack();
  public RevPolishCalc rpCalc = new RevPolishCalc();
  public char ch = ' ';

  /**
   * This method sets the precedence of each operator and is used to see what operation the
   * calculator should do first.
   * 
   * @param ch is the the operator being checked.
   * @return The precedence of operator.
   */
  public int getPrecedence(String ch) {
    if (ch == "+" || ch == "-") {
      return 1;
    } else if (ch == "*" || ch == "/") {
      return 2;
    } else {
      return 0;
    }
  }

  /**
   * This checks if the operator given is actually an operator.
   * 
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
   * 
   * @return the fully evaluated equation that had been converted to reverse polish.
   * @throws InvalidExpressionException when the expression is invalid.
   * @throws BadTypeException when the wrong type is used.
   */
  public float evaluate(String what) throws InvalidExpressionException, BadTypeException {

    String operators = ("+-*/");
    String[] expression = what.split(" ");
    StringBuilder string = new StringBuilder();

    //Checks if the expression could be invalid.
    if (what.contains("/ 0")) {
      throw new InvalidExpressionException("Invalid Expression, you cannot divide by 0.");
    } else if (expression.length < 3) {
      throw new InvalidExpressionException("Invalid Expression, not long enough.");
    }
    
    //Goes through the array of strings. 
    for (String ops : expression) {
      Symbol symbol = Symbol.toSymbol(ops);
      
      //Checks if it is a number and if it is then it adds a space.
      if (ops.matches("[0-9]+")) {
        string.append(ops).append(" ");
      } else if (operators.contains(ops)) {
        values.push(symbol);
        //If the string is a left bracket then push it.
      } else if (ops.equals("(")) {
        values.push(symbol);
      } else if (ops.equals(")")) {
        //Checks if top operator is a left bracket and if it is then pop and add it onto the string.
        while (!values.isEmpty() && !values.top().equals(Symbol.LEFT_BRACKET)) {
          string.append(values.pop()).append(" ");
        }
        values.pop();
      } else {
        while (!values.isEmpty() && getPrecedence(ops) <= getPrecedence(values.top().toString())
            && operatorCheck(ops)) {
          string.append(values.pop()).append(" ");
        }
        values.push(symbol);
      }
    }
    //when the stack is not empty pop whatever is there and add it to the string.
    while (!values.isEmpty()) {
      string.append(values.pop()).append(" ");
    }
    //Deletes the last space in the string in order for it to be able to be calculated correctly.
    string.deleteCharAt(string.length() - 1);
    //Returns the answer which had been calculated in reverse polish first.
    return rpCalc.evaluate(string.toString());
  }

}
