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
  
  public void push(String i) {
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