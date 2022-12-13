package calculator;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestCalcModel {
  CalcModel calcModel;


  @BeforeEach
  public void setup() {
    calcModel = new CalcModel();
  }

  // Test 1
  // This checks if a standard calculator expression can be evaluated correctly.
  // Should pass when all expressions are correctly evaluated.
  @Test
  public void evaluateStandardTest() throws InvalidExpressionException, BadTypeException {
    assertEquals(63.0f, calcModel.evaluate("( 5 * ( 6 + 7 ) ) - 2 ", true),
        "This tests a complicated infix expression and sees if it can be correctly evaluated.");
    assertEquals(65.0f, calcModel.evaluate("( ( ( 24 / 6 ) + ( 12 - 3 ) ) * 5 )", true),
        "This tests a complicated infix expression and sees if it can be correctly evaluated.");
    assertEquals(17.0f, calcModel.evaluate("( ( ( 7 - 4 ) * 5 ) + 2 )", true),
        "This tests a complicated infix expression and sees if it can be correctly evaluated.");
    assertEquals(15.0f, calcModel.evaluate("( ( 50 / ( 6 + 4 ) ) * 3 )", true),
        "This tests a complicated infix expression and sees if it can be correctly evaluated.");
  }

  // Test 2
  // This checks if a reverse polish expression can be evaluated correctly.
  // Should pass when all expressions are evaluated correctly.
  @Test
  public void evaluateRevPolishTest() throws InvalidExpressionException, BadTypeException {
    assertEquals(47.0f, calcModel.evaluate("100 5 / 27 +", false),
        "This tests a reverse polish expression and sees if it can be correctly evaluated.");
    assertEquals(21.0f, calcModel.evaluate("4 2 / 3 8 * + 5 -", false),
        "This tests a reverse polish expression and sees if it can be correctly evaluated.");
    assertEquals(2.0f, calcModel.evaluate("2 5 * 4 + 3 2 * 1 + / ", false),
        "This tests a reverse polish expression and sees if it can be correctly evaluated.");
    assertEquals(47.0f, calcModel.evaluate("18 6 / 3 + 27 9 / 12 + 3 - - 53 +", false),
        "This tests a reverse polish expression and sees if it can be correctly evaluated.");
  }
}
