package calculator;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestStandardCalc {
  public StandardCalc standardCalc;
  public RevPolishCalc revPolishCalc;

  @BeforeEach
  public void setup() {
    standardCalc = new StandardCalc();
    revPolishCalc = new RevPolishCalc();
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
  
  //Test 3
  //Tests if an expression is too short.
  //Should pass when an exception is thrown if the expression is too short.
  @Test
  public void expressionLengthTest() throws InvalidExpressionException {
    assertThrows(InvalidExpressionException.class, () -> standardCalc.evaluate("1 *"), "This tests if the expression length is too small.");
  }
  
  //Test 4
  //Checks if a simple expression given can be correctly evaluated.
  //Should pass when the correct result is given from the evaluated expression.
  @Test
  public void addNumbersTest() throws InvalidExpressionException, BadTypeException {
    assertEquals(5.0f, standardCalc.evaluate("3 + 2"), "This tests an infix expression and sees if it can be correctly evaluated.");
    assertEquals(11.0f, standardCalc.evaluate("6 + 5"), "This tests an infix expression and sees if it can be correctly evaluated.");
    assertEquals(2.0f, standardCalc.evaluate("1 + 1"), "This tests an infix expression and sees if it can be correctly evaluated.");
    assertEquals(7.0f, standardCalc.evaluate("3 + 4"), "This tests an infix expression and sees if it can be correctly evaluated.");
  }
  
}