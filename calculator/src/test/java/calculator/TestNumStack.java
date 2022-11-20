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
  
  @Test
  void isEmptyTest() {
    assertTrue(numStack.isEmpty());
  }
  
  @Test
  void pushTest() {
    numStack.push(7f);
    assertFalse(numStack.isEmpty());
  }
  
  @Test
  void popTest() {
    numStack.push(7f);
    assertFalse(numStack.isEmpty());
    numStack.pop();
    assertTrue(numStack.isEmpty());
  }
  
  @Test
  void popExceptionTest() {
    assertThrows(EmptyStackException.class, () -> numStack.pop().getValue());
  }

}