package calculator;

public class StandardCalc implements Calculator {

  public OpStack values = new OpStack();
  public RevPolishCalc rpCalc = new RevPolishCalc();

  public float evaluate(String what) throws InvalidExpressionException, BadTypeException {

    String[] expression = what.split(" ");
    String operators = ("+-/");

    return rpCalc.evaluate(what);
  } 

}