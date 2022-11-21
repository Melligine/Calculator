package calculator;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestStrStack {
  
  StrStack strStack;

  @BeforeEach
  public void setup() {
    strStack = new StrStack();
  }
  
  //Test 1
  // Tests if a stack is empty
  // Should pass when the stack is empty
  @Test
  void isEmptyTest() {
    assertTrue(strStack.isEmpty(), "this tests if a stack is empty");
  }
  
  // Test 2
  // Tests if a stack is not empty after a string has been pushed into it.
  // Should pass when the stack is not empty.
  @Test
  void pushTest() {
    strStack.push("Test");
    assertFalse(strStack.isEmpty(), "This tests if a stack is not empty");
  }
  

}
