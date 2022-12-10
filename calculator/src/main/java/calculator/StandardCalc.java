package calculator;

public class StandardCalc implements Calculator {

  public OpStack values = new OpStack();
  public RevPolishCalc rpCalc = new RevPolishCalc();
  public char ch = ' ';
  
  public int getPrecedence(String ch) {
    if (ch == "+" || ch == "-") {
      return 1;
    }  else if (ch == "*" || ch == "/") {
      return 2;
    }  else {
      return 0;
    }
  }
  
  public boolean leftAssociativity(String ch) {
    if (ch == "+" || ch == "-" || ch == "/" || ch == "*") {
      return true;
    } else {
      return false;
    }
  }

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
            && leftAssociativity(number)) {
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