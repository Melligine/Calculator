package calculator;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestNumStack {

  NumStack numStack;

  @BeforeEach
  public void setup() {
    numStack = new NumStack();
  }
  
  @Test
  void isEmptyTest() {
    assertTrue(numStack.isEmpty());
  }
  
  @Test
  void pushTest() {
    numStack.push(7f);
    assertFalse(numStack.isEmpty());
  }

}