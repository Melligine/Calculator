package calculator;

import java.util.ArrayList;
import java.util.EmptyStackException;

/**
 * Calculator project stack class which represents a last in first out stack of objects.
 * 
 * @author Zayn Rashid
 *
 */
public class Stack {

  int size = 0;
  ArrayList<Entry> value = new ArrayList<>();

  /**
   * Method is used to return the size of the stack or the number of elements within the stack.
   * 
   * @return size returns the size of stack or number of elements within stack
   */
  public int size() {
    return size;
  }

  /**
   * Push method pushes an element on to the top of the stack(In this case an Entry object).
   * 
   * @param i Entry object being pushed.
   */

  public void push(Entry i) {
    value.add(i);
    size++;
  }

  /**
   * Pop method removes an element from the top of the stack.
   * 
   * @return value.get(size) returns popped object.
   */

  public Entry pop() {
    if (size == 0) {
      throw new EmptyStackException();
    }
    size--;
    Entry popped = value.get(size);
    value.remove(size);
    return popped;
  }

  /**
   * Top method returns object at the top of the stack.
   * 
   * @return topStack returns object at the top of the stack.
   */

  public Entry top() {
    if (size == 0) {
      throw new EmptyStackException();
    }
    Entry topStack = value.get(size - 1);
    return topStack;
  }


}
