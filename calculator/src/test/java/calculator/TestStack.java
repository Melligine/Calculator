package calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.util.EmptyStackException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestStack {
  private Stack stack;

  // In stack i changed many of the data types to Entry so i therefore had to change many of the
  // test data types to Entry as well.

  @BeforeEach
  public void setup() {
    stack = new Stack();
  }


  // Test 1
  // Tests if a stack that has just been created is empty and has a size of 0
  // Should pass if it is true that the stack is empty and has a size of 0
  @Test
  void testSize() {
    Stack stack = new Stack();
    assertEquals(stack.size(), 0,
        "This tests if a stack that has just been created is empty and has a size of 0");
  }


  // Test 2
  // Tests if a stack that has just been created has a size of 1
  // Should pass if it is true that the size of the stack is 1
  @Test
  void testPush() {
    stack.push(new Entry(5));
    assertEquals(stack.size(), 1,
        "This tests if a stack that has just been created has a size of 1");
  }


  // Test 3
  // Tests if you can pop from an empty stack
  // Should pass if you cannot pop from an empty stack
  @Test
  void testEmptyPop() throws BadTypeException {
    assertThrows(EmptyStackException.class, () -> stack.pop().getValue(),
        "This tests if you can't pop from an empty stack");
  }


  // Test 4
  // Tests what happens when you push something onto the stack then pop it and then check the stack.
  // It then checks what happens after you push again when the stack is empty
  // Should pass if it returns the number you pushed after popping it and then checks if the stack
  // is empty. Finally an exception should be thrown if you try to pop twice
  @Test
  void pushThenPop() throws BadTypeException {
    stack.push(new Entry(7));
    assertEquals(stack.pop().getValue(), 7,
        "This tests if it returns a certain number(in this case a 7) and see if it returns it");
    assertEquals(stack.size, 0,
        "This tests if you after you push and pop the 7, then it will give an empty stack");
    assertThrows(EmptyStackException.class, () -> stack.pop().getValue(),
        "This tests if pushing then popping twice will throw an exception which it should");
  }


  // Test 5
  // Tests that after pushing twice and checking the size it will be 2. Popping once then returns
  // the 2nd thing that was pushed and popping again causes the first thing pushed to return. Then
  // checks if there is an empty stack therefore popping again will throw an exception.
  // Should pass when pushing twice, the size should be 2. Then popping twice should cause the stack
  // to be empty. Popping again should throw an exception.
  @Test
  void pushTwice() throws BadTypeException {
    stack.push(new Entry(5));
    stack.push(new Entry(12));
    assertEquals(stack.size, 2, "This test makes sure that pushing twice makes the size 2");
    assertEquals(stack.pop().getValue(), 12,
        "This test makes sure that pushing twice and then popping causes the 2nd thing that was pushed to be returned");
    assertEquals(stack.pop().getValue(), 5,
        "This test makes sure that the next thing returned is the first thing that was pushed");
    assertEquals(stack.size, 0,
        "This tests that when it is pushed twice then popped twice it causes an empty stack");
    assertThrows(EmptyStackException.class, () -> stack.pop().getValue(),
        "This tests if the exception which should be thrown occurs after pushing then popping twice");
  }


  // Test 6
  // Tests if top() can detect the value of the top stack
  // Should pass when it detects the correct value on top which in this case is 5
  @Test
  void pushThenTop() throws BadTypeException {
    stack.push(new Entry(5));
    assertEquals(stack.top().getValue(), 5, "Tests if top() can detect the value of the top stack");
  }


  // Test 7
  // This tests if you can use the top method on an empty stack
  // Should pass when an EmptyStackException is thrown
  @Test
  void emptyTopTest() throws BadTypeException {
    assertThrows(EmptyStackException.class, () -> stack.top().getValue(),
        "This tests if you can top from an empty stack");
  }


  // Test 8
  // Tests the top() method after pushing onto the stack 5 times
  // Should pass when the correct value that is on the top stack is returned which in this case is 3
  @Test
  void pushMultipleThenTopTest() throws BadTypeException {
    stack.push(new Entry(5));
    stack.push(new Entry(13));
    stack.push(new Entry(8));
    stack.push(new Entry(9));
    stack.push(new Entry(3));
    assertEquals(stack.top().getValue(), 3,
        "Tests if top() can detect the value of the top stack after multiple pushes");
  }


  // Test 9
  // Tests if the stack can handle 1000 pushes into it to see if it increases in size
  // Should pass when the test is able to push 1000 times into the stack and it increases in size
  @Test
  void pushManyTest() throws BadTypeException {
    int i = 0;
    Entry value = new Entry(i);
    while (i < 1001) {
      stack.push(value);
      assertEquals(stack.size, i + 1,
          "Tests if stack can handle lots of pushes into it (in this case 1000) and see if it increases in size");
      i++;
    }
  }


  // Test 10
  // Tests pushing 10 times then popping 3 times to see if size shows the correct stack size.
  // Should pass when the test is able to push 10 times then pop 3 times and being able to return
  // the stack size of 7.
  @Test
  void pushManyPopFewTest() throws BadTypeException {
    stack.push(new Entry(1));
    stack.push(new Entry(2));
    stack.push(new Entry(3));
    stack.push(new Entry(4));
    stack.push(new Entry(5));
    stack.push(new Entry(6));
    stack.push(new Entry(7));
    stack.push(new Entry(8));
    stack.push(new Entry(9));
    stack.push(new Entry(10));
    assertEquals(stack.pop().getValue(), 10,
        "The most recent push should be popped from the stack which is 10");
    assertEquals(stack.pop().getValue(), 9,
        "The second most recent push should be popped from the stack which is 9");
    assertEquals(stack.pop().getValue(), 8,
        "The Third most recent push should be popped from the stack which is 8");
    assertEquals(stack.size, 7, "The stack size should be 7 after 3 pops");
  }

}
