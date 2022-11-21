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

}
