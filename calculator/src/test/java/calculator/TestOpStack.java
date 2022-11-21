package calculator;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestOpStack {
  
  OpStack opStack;

  @BeforeEach
  public void setup() {
    opStack = new OpStack();
  }
  
  @Test
  void isEmptyTest() {
    assertTrue(opStack.isEmpty(), "This tests if a stack is empty");
  }

}
