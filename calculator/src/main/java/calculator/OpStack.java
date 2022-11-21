package calculator;

public class OpStack {

  private Stack opStack;

  public OpStack() {
    this.opStack = new Stack();
  }

  public void push(Symbol i) {
  }

  public Symbol pop() {
    return null;
  }

  public boolean isEmpty() {
    return opStack.size() == 0;
  }
}
