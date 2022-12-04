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
  
  @Test
  public void calculatorImplementationTest() {
    assertTrue(revPolishCalc instanceof Calculator);
  }
  
  @Test
  public void evaluateResultTest() throws InvalidExpressionException, BadTypeException{
    assertEquals(5.0f, revPolishCalc.evaluate("2 3 +"));
    assertEquals(8.0f, revPolishCalc.evaluate("11 3 -"));
    assertEquals(9.0f, revPolishCalc.evaluate("3 3 *"));
    assertEquals(4.0f, revPolishCalc.evaluate("16 4 /"));
    
  }
  
  @Test
  public void evaluateHarderResultsTest() throws InvalidExpressionException, BadTypeException {
    assertEquals(47.0f, revPolishCalc.evaluate("100 5 / 27 +"));
    assertEquals(21.0f, revPolishCalc.evaluate("4 2 / 3 8 * + 5 -"));
    assertEquals(2.0f, revPolishCalc.evaluate("2 5 * 4 + 3 2 * 1 + / "));
    assertEquals(47.0f, revPolishCalc.evaluate("18 6 / 3 + 27 9 / 12 + 3 - - 53 +"));
  }
  
  @Test
  public void divideByZeroTest() throws InvalidExpressionException {
    assertThrows(InvalidExpressionException.class, () -> revPolishCalc.evaluate("/ 0"));
  }
  
  @Test
  public void expressionLengthTest() throws InvalidExpressionException {
    assertThrows(InvalidExpressionException.class, () -> revPolishCalc.evaluate("17 *"));
  }
  
  

}
