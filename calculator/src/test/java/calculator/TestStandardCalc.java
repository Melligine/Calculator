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

  // Test 1
  // checks if StandardCalc correctly implements Calculator.
  // Should pass when StandardCalc has correctly implemented Calculator.
  @Test
  public void calculatorImplementationTest() {
    assertTrue(standardCalc instanceof Calculator);
  }

  // Test 2
  // Tests if an expression has a division by 0 in it.
  // Should pass when an exception is thrown if there is a division by 0 in an exception.
  @Test
  public void divideByZeroTest() throws InvalidExpressionException {
    assertThrows(InvalidExpressionException.class, () -> standardCalc.evaluate("/ 0"),
        "This tests if there is a division by 0 in an expression.");
  }

  // Test 3
  // Tests if an expression is too short.
  // Should pass when an exception is thrown if the expression is too short.
  @Test
  public void expressionLengthTest() throws InvalidExpressionException {
    assertThrows(InvalidExpressionException.class, () -> standardCalc.evaluate("1 *"),
        "This tests if the expression length is too small.");
  }

  // Test 4
  // Checks if a simple expression given can be correctly evaluated.
  // Should pass when the correct result is given from the evaluated expression.
  @Test
  public void addTwoNumbersTest() throws InvalidExpressionException, BadTypeException {
    assertEquals(5.0f, standardCalc.evaluate("3 + 2"),
        "This tests an infix expression and sees if it can be correctly evaluated.");
    assertEquals(11.0f, standardCalc.evaluate("6 + 5"),
        "This tests an infix expression and sees if it can be correctly evaluated.");
    assertEquals(2.0f, standardCalc.evaluate("1 + 1"),
        "This tests an infix expression and sees if it can be correctly evaluated.");
    assertEquals(7.0f, standardCalc.evaluate("3 + 4"),
        "This tests an infix expression and sees if it can be correctly evaluated.");
  }

  // Test 5
  // Checks if a simple expression given can be correctly evaluated.
  // Should pass when the correct result is given from the evaluated expression.
  @Test
  public void divideTwoNumbersTest() throws InvalidExpressionException, BadTypeException {
    assertEquals(2.0f, standardCalc.evaluate("4 / 2"),
        "This tests an infix expression and sees if it can be correctly evaluated.");
    assertEquals(2.0f, standardCalc.evaluate("12 / 6"),
        "This tests an infix expression and sees if it can be correctly evaluated.");
    assertEquals(3.0f, standardCalc.evaluate("9 / 3"),
        "This tests an infix expression and sees if it can be correctly evaluated.");
    assertEquals(4.0f, standardCalc.evaluate("8 / 2"),
        "This tests an infix expression and sees if it can be correctly evaluated.");
  }

  // Test 6
  // Checks if a simple expression given can be correctly evaluated.
  // Should pass when the correct result is given from the evaluated expression.
  @Test
  public void minusTwoNumbersTest() throws InvalidExpressionException, BadTypeException {
    assertEquals(2.0f, standardCalc.evaluate("4 - 2"),
        "This tests an infix expression and sees if it can be correctly evaluated.");
    assertEquals(12.0f, standardCalc.evaluate("15 - 3"),
        "This tests an infix expression and sees if it can be correctly evaluated.");
    assertEquals(4.0f, standardCalc.evaluate("10 - 6"),
        "This tests an infix expression and sees if it can be correctly evaluated.");
    assertEquals(9.0f, standardCalc.evaluate("17 - 8"),
        "This tests an infix expression and sees if it can be correctly evaluated.");
  }

  // Test 7
  // Checks if a simple expression given can be correctly evaluated.
  // Should pass when the correct result is given from the evaluated expression.
  @Test
  public void multiplyTwoNumbersTest() throws InvalidExpressionException, BadTypeException {
    assertEquals(8.0f, standardCalc.evaluate("4 * 2"),
        "This tests an infix expression and sees if it can be correctly evaluated.");
    assertEquals(36.0f, standardCalc.evaluate("6 * 6"),
        "This tests an infix expression and sees if it can be correctly evaluated.");
    assertEquals(9.0f, standardCalc.evaluate("3 * 3"),
        "This tests an infix expression and sees if it can be correctly evaluated.");
    assertEquals(4.0f, standardCalc.evaluate("2 * 2"),
        "This tests an infix expression and sees if it can be correctly evaluated.");
  }

  // Test 8
  // Checks if a simple expression with brackets given can be correctly evaluated.
  // Should pass when the correct result is given from the evaluated expression.
  @Test
  public void multipleNumbersWithBracketsTest()
      throws InvalidExpressionException, BadTypeException {
    assertEquals(10.0f, standardCalc.evaluate("( 5 + 2 ) + 3"),
        "This tests an infix expression with brackets and sees if it can be correctly evaluated.");
    assertEquals(8.0f, standardCalc.evaluate("( 2 * 2 ) * 2"),
        "This tests an infix expression with brackets and sees if it can be correctly evaluated.");
    assertEquals(5.0f, standardCalc.evaluate("( 10 - 3 ) - 2"),
        "This tests an infix expression and sees if it can be correctly evaluated.");
    assertEquals(2.0f, standardCalc.evaluate("( 8 / 2 ) / 2"),
        "This tests an infix expression and sees if it can be correctly evaluated.");
  }

  // Test 9
  // Checks if a simple expression without brackets given can be correctly evaluated.
  // Should pass when the correct result is given from the evaluated expression.
  @Test
  public void multipleNumbersWithoutBracketsTest()
      throws InvalidExpressionException, BadTypeException {
    assertEquals(8.0f, standardCalc.evaluate("2 + 2 + 2 + 2"),
        "This tests a long infix expression without brackets and sees if it can be correctly evaluated.");
    assertEquals(27.0f, standardCalc.evaluate("3 * 3 * 3"),
        "This tests a long infix expression without brackets and sees if it can be correctly evaluated.");
    assertEquals(4.0f, standardCalc.evaluate("8 / 4 / 2"),
        "This tests a long infix expression without brackets and sees if it can be correctly evaluated.");
    assertEquals(9.0f, standardCalc.evaluate("10 - 4 - 3"),
        "This tests a long infix expression without brackets and sees if it can be correctly evaluated.");
  }

  // Test 10
  // Checks if a complicated expression can be correctly evaluated.
  // Should pass when the correct result is given from the evaluated expression.
  @Test
  public void complicatedExpresionsTest() throws InvalidExpressionException, BadTypeException {
    assertEquals(63.0f, standardCalc.evaluate("( 5 * ( 6 + 7 ) ) - 2 "),
        "This tests a complicated infix expression and sees if it can be correctly evaluated.");
    assertEquals(65.0f, standardCalc.evaluate("( ( ( 24 / 6 ) + ( 12 - 3 ) ) * 5 )"),
        "This tests a complicated infix expression and sees if it can be correctly evaluated.");
    assertEquals(17.0f, standardCalc.evaluate("( ( ( 7 - 4 ) * 5 ) + 2 )"),
        "This tests a complicated infix expression and sees if it can be correctly evaluated.");
    assertEquals(15.0f, standardCalc.evaluate("( ( 50 / ( 6 + 4 ) ) * 3 )"),
        "This tests a complicated infix expression and sees if it can be correctly evaluated.");
  }
}
