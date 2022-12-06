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
  
}