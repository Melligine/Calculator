package calculator;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestStandardCalc {
  public StandardCalc standardCalc;

  @BeforeEach
  public void setup() {
    standardCalc = new StandardCalc();
  }
  
  //Test 1
  //checks if StandardCalc correctly implements Calculator.
  //Should pass when StandardCalc has correctly implemented Calculator.
  @Test
  public void calculatorImplementationTest() {
    assertTrue(standardCalc instanceof Calculator);
  }
  
  //Test 2
  //Tests if an expression has a division by 0 in it.
  //Should pass when an exception is thrown if there is a division by 0 in an exception.
  @Test
  public void divideByZeroTest() throws InvalidExpressionException {
    assertThrows(InvalidExpressionException.class, () -> standardCalc.evaluate("/ 0"), "This tests if there is a division by 0 in an expression.");
  }
  
  //Test 5
  //Tests if an expression is too short.
  //Should pass when an exception is thrown if the expression is too short.
  @Test
  public void expressionLengthTest() throws InvalidExpressionException {
    assertThrows(InvalidExpressionException.class, () -> standardCalc.evaluate("17 *"), "This tests if the expression length is too small.");
  }
  
}