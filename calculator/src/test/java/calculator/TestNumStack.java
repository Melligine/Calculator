package calculator;

import static org.junit.jupiter.api.Assertions.*;
import java.util.EmptyStackException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestNumStack {

  NumStack numStack;

  @BeforeEach
  public void setup() {
    numStack = new NumStack();
  }

  // Test 1
  // Tests if a stack is empty
  // Should pass when the stack is empty
  @Test
  void isEmptyTest() {
    assertTrue(numStack.isEmpty(), "This tests if a stack is empty");
  }

  // Test 2
  // Tests if a stack is not empty after something has been pushed into it
  // Should pass when the stack is not empty
  @Test
  void pushTest() {
    numStack.push(7f);
    assertFalse(numStack.isEmpty(), "This tests if a stack is not empty");
  }

  // Test 3
  // Tests if a stack is not empty after something has been pushed, then checks if the stack is
  // empty after popping.
  // Tests should pass when the stack isn't empty after something being pushed onto the stack as
  // well as the stack being empty after a pop occurs.
  @Test
  void popTest() throws BadTypeException {
    numStack.push(7f);
    assertFalse(numStack.isEmpty(), "This tests if a stack is not empty");
    numStack.pop();
    assertTrue(numStack.isEmpty(), "This tests if a stack is empty");
  }

  // Test 4
  // Tests if an exception is thrown after popping an empty stack.
  // Should pass when an EmptyStackException is thrown after popping an empty stack.
  @Test
  void popExceptionTest() {
    assertThrows(EmptyStackException.class, () -> numStack.pop(),
        "This tests if an exception is thrown if you pop an empty stack");
  }

  // Test 5
  // Tests if top() does not remove something from the top of the stack
  // Should pass when numstack.top(); gives a False.
  @Test
  void pushThenTop() throws BadTypeException {
    numStack.push(5f);
    assertFalse(numStack.isEmpty(), "This tests if a stack is not empty");
    numStack.top();
    assertFalse(numStack.isEmpty(), "This tests if a stack is not empty after using top()");
  }


}
