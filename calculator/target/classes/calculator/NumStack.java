package calculator;

import java.util.EmptyStackException;

/**
 * The NumStack Class implements a stack of integer values.
 * 
 * @author Zayn Rashid
 *
 */
public class NumStack {

  private Stack numStack;
  
  /**
   *Constructor to initialise numStack.
   * 
   */
  public NumStack() {
    this.numStack = new Stack();
  }
  
  /**
   * The push element pushes an element on to the top of the stack.
   * 
   * @param i object being pushed
   */
  public void push(float i) {
    numStack.push(new Entry(i));
  }
  
  /**
   * The pop method removes an element from the top of the stack.
   * 
   * @return numStack.pop() returns popped object.
   */
  public float pop() throws BadTypeException, EmptyStackException {
    return numStack.pop().getValue();
  }
  
  /**
   * The isEmpty method checks if the stack is empty.
   * 
   * @return numStack.size() == 0 checks if the stack is empty.
   */
  public boolean isEmpty() {
    return numStack.size() == 0;
  }
    
  /**
   * Top method returns object at the top of the stack.
   * 
   * @return topStack returns object at the top of the stack.
   */
  public float top() throws BadTypeException, EmptyStackException {
    return numStack.top().getValue();
  }
  

}