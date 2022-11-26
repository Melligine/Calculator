package calculator;

import static org.junit.jupiter.api.Assertions.*;
import java.util.EmptyStackException;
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
  
  

}
