package calculator;

public class StandardCalc implements Calculator {

  public OpStack values = new OpStack();
  public RevPolishCalc rpCalc = new RevPolishCalc();
  public char ch = ' ';

  public float evaluate(String what) throws InvalidExpressionException, BadTypeException {

    String operators = ("+-*/");
    String[] expression = what.split(" ");
    StringBuilder string = new StringBuilder();
    Symbol symInvalid = Symbol.INVALID;
    
    if (what.contains("/ 0")) {
      throw new InvalidExpressionException("Invalid Expression, you cannot divide by 0.");
    } else if (expression.length < 3) {
      throw new InvalidExpressionException("Invalid Expression, not long enough.");
    }
    
    for (String number : expression) {
      Symbol symbol = Symbol.toSymbol(number);
    }
    
    return rpCalc.evaluate(string.toString());
  } 

}