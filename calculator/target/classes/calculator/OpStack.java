package calculator;

import java.util.EmptyStackException;

/**
 * The OpStack implements a stack of symbols.
 * 
 * @author Zayn Rashid
 *
 */
public class OpStack {

  private Stack opStack;
  
  /**
   * Constructor to initialise opStack.
   * 
   */
  public OpStack() {
    this.opStack = new Stack();
  }
  
  /**
   * The push method pushes an element on to the top of the stack.
   * 
   * @param i Symbol being pushed
   */
  public void push(Symbol i) {
    opStack.push(new Entry(i));
  }
  
  /**
   * The pop method removes a symbol from the top of the stack.
   * 
   * @return opStack.pop() returns popped object.
   * @throws BadTypeException when there is a bad type exception when wrong type is used.
   */
  public Symbol pop() throws BadTypeException, EmptyStackException {
    return opStack.pop().getSymbol();
  }
  
  /**
   * The isEmpty method checks if the stack is empty.
   * 
   * @return opStack.size() == 0 checks if the stack is empty.
   */
  public boolean isEmpty() {
    return opStack.size() == 0;
  }
  
  /**
   * Top method returns object at the top of the stack.
   * 
   * @return topStack returns object at the top of the stack.
   */
  public Symbol top() throws BadTypeException, EmptyStackException {
    return opStack.top().getSymbol();
  }
}
