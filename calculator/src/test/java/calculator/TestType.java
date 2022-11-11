package calculator;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TestType {
  
 
  // Test 1 
  // This tests to see if the toString will return the type that is inputed.
  // Should return the type that is inputed.
  @Test
  void test() {
    assertEquals("Number", Type.NUMBER.toString(), "The toString should return the type Number");
    assertEquals("Symbol", Type.SYMBOL.toString(), "The toString should return the type Symbol");
    assertEquals("String", Type.STRING.toString(), "The toString should return the type String");
    assertEquals("Invalid", Type.INVALID.toString(), "The toString should return the type Invalid");
  }

}
