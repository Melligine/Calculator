package calculator;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestRevPolishCalc {
  public RevPolishCalc revPolishCalc;

  @BeforeEach
  public void setup() {
    revPolishCalc = new RevPolishCalc();
  }

  // Test 1
  // checks if RevPolishCalc correctly implements Calculator.
  // Should pass when RevPolishCalc has correctly implemented Calculator.
  @Test
  public void calculatorImplementationTest() {
    assertTrue(revPolishCalc instanceof Calculator);
  }

  // Test 2
  // Checks if a simple expression given can be correctly evaluated.
  // Should pass when the correct result is given from the evaluated expression.
  @Test
  public void evaluateResultTest() throws InvalidExpressionException, BadTypeException {
    assertEquals(5.0f, revPolishCalc.evaluate("2 3 +"),
        "This tests a reverse polish expression and sees if it can be correctly evaluated.");
    assertEquals(8.0f, revPolishCalc.evaluate("11 3 -"),
        "This tests a reverse polish expression and sees if it can be correctly evaluated.");
    assertEquals(9.0f, revPolishCalc.evaluate("3 3 *"),
        "This tests a reverse polish expression and sees if it can be correctly evaluated.");
    assertEquals(4.0f, revPolishCalc.evaluate("16 4 /"),
        "This tests a reverse polish expression and sees if it can be correctly evaluated.");
  }

  // Test 3
  // Checks if more complicated expressions given can be correctly evaluated.
  // Should pass when the correct result is given from the evaluated expression.
  @Test
  public void evaluateHarderResultsTest() throws InvalidExpressionException, BadTypeException {
    assertEquals(47.0f, revPolishCalc.evaluate("100 5 / 27 +"),
        "This tests a reverse polish expression and sees if it can be correctly evaluated.");
    assertEquals(21.0f, revPolishCalc.evaluate("4 2 / 3 8 * + 5 -"),
        "This tests a reverse polish expression and sees if it can be correctly evaluated.");
    assertEquals(2.0f, revPolishCalc.evaluate("2 5 * 4 + 3 2 * 1 + / "),
        "This tests a reverse polish expression and sees if it can be correctly evaluated.");
    assertEquals(47.0f, revPolishCalc.evaluate("18 6 / 3 + 27 9 / 12 + 3 - - 53 +"),
        "This tests a reverse polish expression and sees if it can be correctly evaluated.");
  }

  // Test 4
  // Tests if an expression has a division by 0 in it.
  // Should pass when an exception is thrown if there is a division by 0 in an exception.
  @Test
  public void divideByZeroTest() throws InvalidExpressionException {
    assertThrows(InvalidExpressionException.class, () -> revPolishCalc.evaluate("/ 0"),
        "This tests if there is a division by 0 in an expression.");
  }

  // Test 5
  // Tests if an expression is too short.
  // Should pass when an exception is thrown if the expression is too short.
  // @Test
  // public void expressionLengthTest() throws InvalidExpressionException {
  // assertThrows(InvalidExpressionException.class, () -> revPolishCalc.evaluate("1 *"), "This tests
  // if the expression length is too small.");
  // }



}
