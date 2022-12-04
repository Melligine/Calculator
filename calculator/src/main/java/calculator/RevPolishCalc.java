package calculator;

public class RevPolishCalc implements Calculator {

  public NumStack values = new NumStack();
  

  public float evaluate(String what) throws InvalidExpressionException, BadTypeException {

    String[] expression = what.split(" ");
    String operators = ("+-*/");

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
