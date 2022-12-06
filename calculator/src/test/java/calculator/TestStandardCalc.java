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
  //Checks if a simple expression given can be correctly evaluated(checks if it still works within StandardCalc.
  //Should pass when the correct result is given from the evaluated expression.
  @Test
  public void evaluateResultTest() throws InvalidExpressionException, BadTypeException{
    assertEquals(5.0f, standardCalc.evaluate("2 3 +"), "This tests a standard expression and sees if it can be correctly evaluated.");
    assertEquals(8.0f, standardCalc.evaluate("11 3 -"), "This tests a standard expression and sees if it can be correctly evaluated.");
    assertEquals(9.0f, standardCalc.evaluate("3 3 *"), "This tests a standard expression and sees if it can be correctly evaluated.");
    assertEquals(4.0f, standardCalc.evaluate("16 4 /"), "This tests a standard expression and sees if it can be correctly evaluated.");
  }
  
}