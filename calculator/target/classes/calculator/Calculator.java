package calculator; 

interface Calculator {
  public float evaluate(String what) throws InvalidExpressionException, BadTypeException;
  
}