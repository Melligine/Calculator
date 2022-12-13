package calculator;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TestSymbol {

  // Test 1
  // This tests to see if the toString returns each of the different symbols needed.
  // Should return each of the different symbols.
  @Test
  void symbolTest() {
    assertEquals("(", Symbol.LEFT_BRACKET.toString(),
        "Tests to see if the toString returns the left bracket symbol");
    assertEquals(")", Symbol.RIGHT_BRACKET.toString(),
        "Tests to see if the toString returns the right bracket symbol");
    assertEquals("*", Symbol.TIMES.toString(),
        "Tests to see if the toString returns the times symbol");
    assertEquals("/", Symbol.DIVIDE.toString(),
        "Tests to see if the toString returns the divide symbol");
    assertEquals("+", Symbol.PLUS.toString(),
        "Tests to see if the toString returns the plus symbol");
    assertEquals("-", Symbol.MINUS.toString(),
        "Tests to see if the toString returns the minus symbol");
    assertEquals("Invalid", Symbol.INVALID.toString(),
        "Tests to see if the toString returns the Invalid symbol");
  }

}
