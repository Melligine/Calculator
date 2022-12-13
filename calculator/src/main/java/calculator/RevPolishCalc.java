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
   * 
   * @param what String expression
   * @return result
   */
  public float evaluate(String what) throws InvalidExpressionException, BadTypeException {

    String[] expression = what.split(" ");
    String operators = ("+-*/");
    
    //Throws error if you try to divide by 0.
    if (what.contains("/ 0")) {
      throw new InvalidExpressionException("Invalid Expression, you cannot divide by 0.");
    }
    
    //Goes through the array of strings.
    for (String number : expression) {
      float number1;
      float number2;
      
      if (!operators.contains(number)) {
        //Push the value of number.
        values.push(Float.valueOf(number));
      } else {

        //Checks for each operator and then does the calculation depending on that operator.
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
