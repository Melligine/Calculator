package calculator;

import java.util.EmptyStackException;

public class NumStack {

  private Stack numStack;

  public NumStack() {
    this.numStack = new Stack();
  }

  public void push(float i) {
    numStack.push(new Entry(i));
  }

  public Entry pop() {
    return numStack.pop();
  }

  public boolean isEmpty() {
    return numStack.size() == 0;
  }

}