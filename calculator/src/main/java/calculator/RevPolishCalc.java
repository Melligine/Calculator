package calculator;

/**
 * This class evaluates Reverse polish string expressions. 
 * 
 * @author Zayn Rashid
 *
 */
public class RevPolishCalc implements Calculator {

  public NumStack values = new NumStack();
  
  /**
   * the evaluate() method takes a string expression and returns the answer to it.
   * @param what   String expression
   * @return result
   */
  public float evaluate(String what) throws InvalidExpressionException, BadTypeException {
    
    String[] expression = what.split(" ");
    String operators = ("+-*/");
    
    if (what.contains("/ 0")) {
      throw new InvalidExpressionException("Invalid Expression, you cannot divide by 0.");
    } else if (expression.length < 3) {
      throw new InvalidExpressionException("Invalid Expression, not long enough.");
    }

    for (String number : expression) {
      float number1;
      float number2;

      if (!operators.contains(number)) {
        values.push(Float.valueOf(number));
      } else {

        switch (number) {
          case "+":
            number1 = values.pop();
            number2 = values.pop();
            values.push(Float.valueOf(number1 + number2));
            break;
          case "-":
            number2 = values.pop();
            number1 = values.pop();
            values.push(Float.valueOf(number1 - number2));
            break;
          case "*":
            number1 = values.pop();
            number2 = values.pop();
            values.push(Float.valueOf(number1 * number2));
            break;
          case "/":
            number1 = values.pop();
            number2 = values.pop();
            values.push(Float.valueOf(number2 / number1));
            break;
          default:
            throw new InvalidExpressionException("Invalid Expression, Invalid operator");
        }
      }

    }

    return values.pop();
  }

}
