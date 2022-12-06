package calculator;

import java.util.EmptyStackException;

/**
 * The StrStack implements a stack of strings.
 * 
 * @author Zayn Rashid
 *
 */
public class StrStack {
  
  private Stack strStack;
  
  /**
   * Constructor to initialise strStack.
   * 
   */
  public StrStack() {
    this.strStack = new Stack();
  }
  
  /**
   * The push method pushes an element on to the top of the stack.
   * 
   * @param i String being pushed.
   */
  public void push(String i) {
    strStack.push(new Entry(i));
  }
  
  /**
   * The pop method removes an element from the top of the stack.
   * 
   * @return strStack.pop().getString returns popped object.
   * @throws BadTypeException when there is a bad type exception when wrong type is used.
   */
  public String pop() throws BadTypeException, EmptyStackException {
    return strStack.pop().getString();
  }
  
  /**
   * The isEmpty method checks if the stack is empty.
   * 
   * @return strStack.size() == 0 checks if the stack is empty.
   */
  public boolean isEmpty() {
    return strStack.size() == 0;
  }
  
  /**
   * Top method returns object at the top of the stack.
   * 
   * @return topStack returns object at the top of the stack.
   */
  public String top() throws BadTypeException, EmptyStackException {
    return strStack.top().getString();
  }
  
}