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
  
  // Test 1
  // Tests if a stack is empty.
  // Should pass when the stack is empty.
  @Test
  void isEmptyTest() {
    assertTrue(opStack.isEmpty(), "This tests if a stack is empty");
  }
  
  // Test 2
  // Tests if a stack is not empty after a symbol has been pushed into it.
  // Should pass when the stack is not empty.
  @Test
  void pushTest() {
    opStack.push(Symbol.PLUS);
    assertFalse(opStack.isEmpty());
  }

}
