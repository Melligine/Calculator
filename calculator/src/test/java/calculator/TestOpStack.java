package calculator;

import static org.junit.jupiter.api.Assertions.*;
import java.util.EmptyStackException;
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

  // Test 3
  // Tests if a stack is not empty after something has been pushed, then checks if the stack is
  // empty after popping.
  // Tests should pass when the stack isn't empty after something being pushed onto the stack as
  // well as the stack being empty after a pop occurs.
  @Test
  void popTest() throws BadTypeException {
    opStack.push(Symbol.PLUS);
    assertFalse(opStack.isEmpty(), "This tests if a stack is not empty");
    opStack.pop();
    assertTrue(opStack.isEmpty(), "This tests if a stack is empty");
  }

  // Test 4
  // Tests if an exception is thrown after popping an empty stack.
  // Should pass when an EmptyStackException is thrown after popping an empty stack.
  @Test
  void popExceptionTest() {
    assertThrows(EmptyStackException.class, () -> opStack.pop(),
        "This tests if an exception is thrown if you pop an empty stack");
  }

  // Test 5
  // Tests if top() does not remove something from the top of the stack
  // Should pass when numstack.top(); gives a False.
  @Test
  void pushThenTop() throws BadTypeException {
    opStack.push(Symbol.PLUS);
    assertFalse(opStack.isEmpty(), "This tests if a stack is not empty");
    opStack.top();
    assertFalse(opStack.isEmpty(), "This tests if a stack is not empty after using top()");
  }

}
