package calculator;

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
  
  public String pop() {
    return null;
  }
  
  /**
   * The isEmpty method checks if the stack is empty.
   * 
   * @return strStack.size() == 0 checks if the stack is empty.
   */
  public boolean isEmpty() {
    return strStack.size() == 0;
  }
  
}