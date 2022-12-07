package calculator;

public class StandardCalc implements Calculator {

  public OpStack values = new OpStack();
  public RevPolishCalc rpCalc = new RevPolishCalc();
  public char ch = ' ';

  public float evaluate(String what) throws InvalidExpressionException, BadTypeException {

    String operators = ("+-/*");
    String[] expression = what.split(" ");
    Stack stack = new Stack();
    StringBuilder string = new StringBuilder();

    return rpCalc.evaluate(string.toString());
  } 

}