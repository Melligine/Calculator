package calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TestEntry {
  Entry entry;

  private Entry hashTest1 = new Entry("Test");
  private Entry hashTest2 = new Entry("Test");
  private Entry stringTest = new Entry("Test");
  private Entry numberTest = new Entry(5);
  private Entry symbolTest = new Entry(Symbol.TIMES);
  private Entry invalidTest = new Entry();

  // The getter tests also test the BadTypeException.

  // Test 1
  // Tests the constructors for the different types required to see if the constructors are called
  // correctly.
  // Should pass when the constructors are called correctly.
  @Test
  void constructorTest() {
    assertEquals(stringTest.getType(), Type.STRING);
    assertEquals(symbolTest.getType(), Type.SYMBOL);
    assertEquals(numberTest.getType(), Type.NUMBER);
  }

  // Test 2
  // Tests the getter for String and checks if it throws a BadTypeException.
  // Should pass when a BadTypeException is not thrown if it is given a string.
  @Test
  void getStringTest() {
    entry = new Entry(Symbol.MINUS);
    assertThrows(BadTypeException.class, () -> entry.getString(),
        "This tests the getter for String and if there isn't, it throws a BadTypeException");
    entry = new Entry("Test");
    assertDoesNotThrow(() -> entry.getString(),
        "This tests the getter for String and since there is, it will not throw an exception");
  }

  // Test 3
  // Tests the getter for Symbol and checks if it throws a BadTypeException.
  // Should pass when a BadTypeException is thrown since a Symbol isn't inputed and is instead a
  // string. A symbol such as * would need to be inputed instead.
  @Test
  void getSymbolTest() {
    entry = new Entry("Test");
    assertThrows(BadTypeException.class, () -> entry.getSymbol(),
        "This tests the getter for Symbol and if there isn't, it throws a BadTypeException");
    entry = new Entry(Symbol.TIMES);
    assertDoesNotThrow(() -> entry.getSymbol(),
        "This tests the getter for Symbol and since there is, it will not throw an exception");
  }

  // Test 4
  // Tests the getter for Value and checks if it throws a BadTypeException.
  // Should pass when a BadTypeException is thrown since a number isn't inputed and instead a
  // string. A number such as 5 would need to be inputed instead.
  @Test
  void getValueTest() {
    entry = new Entry("Test");
    assertThrows(BadTypeException.class, () -> entry.getValue(),
        "This tests the getter for Value and if there isn't it throws a BadTypeException");
    entry = new Entry(5);
    assertDoesNotThrow(() -> entry.getValue(),
        "This tests the getter for Value and since there is, it will not throw an exception");
  }

  // Test 5
  // This tests if the returned string from the toString is correct when it is the same as the
  // inputed data type.
  // Should pass when the correct String is returned which it will in each case since each of the
  // inputed data type is correct.
  @Test
  void toStringTypeTest() {
    assertEquals(stringTest.toString(), "String: Test");
    assertEquals(symbolTest.toString(), "Symbol: *");
    assertEquals(numberTest.toString(), "Number: 5.0");
    assertEquals(invalidTest.toString(), "Invalid");
  }


  // Test 6
  // This tests if the 2 objects that are entered are equal in terms of hash value.
  // Should pass when the test hash code strings are equal to each other.
  @Test
  void testHashCode() {
    assertTrue(hashTest1.hashCode() == hashTest2.hashCode(),
        "This tests if the 2 Entry objects are equal in terms of their hashcode value");
  }

  // Test 7
  // This tests if the hash code and the equals methods are able to function correctly together and
  // checks if the 2 objects are equal in value.
  // Should pass when both objects are equal in value.
  @Test
  void testEquals() {
    assertTrue(hashTest1.equals(hashTest2) && hashTest2.equals(hashTest1),
        "This tests if the hashcode and the equals methods are able to work together and checks if the two objects are equal");

  }


}
