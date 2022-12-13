package calculator;

import java.util.Scanner;
import java.util.function.Consumer;

/**
 * This class specifies what a View must be able to do. In particular it allows us to dynamically
 * set observers for view events. This code was adapted from dave's code in MVC-separated found in
 * https://moodle.royalholloway.ac.uk/course/view.php?id=1470&sectionid=141860 File name: $HeadURL:
 * https://svn.cs.rhul.ac.uk/personal/dave/CS2800Examples/MVC-separated/trunk/src/main/java/calculator/cs2800/AsciiView.java
 * $
 * 
 * @author dave adapted by Zayn Rashid
 * 
 */
public class AsciiView implements ViewInterface {
  /**
   * The arithmetic expression that need to be resolved.
   */
  private String expression;
  /**
   * The observer of the Calculate action.
   */
  Observer calc = null;
  /**
   * The observer of the "change type of calculation" event.
   */
  Consumer<OpType> changeType = null;

  /**
   * This is the main method of the class that keeps prompting for questions and notifies the
   * appropriate observers in order to print answers. The method returns when a Q is entered.
   */
  public void menu() {
    Scanner s = new Scanner(System.in);
    boolean finished = false;
    help();

    // The order of these checks is critical because hasNext blocks
    while (!finished && s.hasNext()) {
      String t = s.next();
      switch (t.charAt(0)) {
        case 'C':
          if (calc != null) {
            calc.tellObserver();
          }
          break;
        case 'I':
          if (changeType != null) {
            changeType.accept(OpType.INFIX);
          }
          break;
        case 'P':
          if (changeType != null) {
            changeType.accept(OpType.REVPOLISH);
          }
          break;
        case '?':
          expression = t.substring(1);
          System.out.println("Expression set to: " + expression);
          break;
        case 'Q':
          System.out.println("Bye");
          finished = true;
          break;
        default:
          help();
      }
    }
    s.close();
  }

  /**
   * A help text string.
   */
  private void help() {
    System.out.println("Use one of the following:");
    System.out.println("  ?Expression - to set expression");
    System.out.println("  P - to change to postfix");
    System.out.println("  I - to change to infix");
    System.out.println("  C - to calculate");
    System.out.println("  Q - to exit");
  }

  /**
   * This allows a new observer to be added to the calculate action.
   * 
   * @param observer the Observer to be notified.
   */
  public void addCalcObserver(Observer observer) {
    calc = observer;
  }

  /**
   * This allows a new observer to be added to the change calculate strategy action.
   * 
   * @param consumer the Observer to be notified.
   */
  public void addTypeObserver(Consumer<OpType> consumer) {
    changeType = consumer;
  }

  /**
   * A hook to expose the question to another class.
   * 
   * @return the arithmetic expression to be evaluated.
   */
  public String getExpression() {
    return expression;
  }

  /**
   * A hook to allow the answer to be displayed.
   * 
   * @param answer the evaluated answer.
   */
  public void setAnswer(String answer) {
    System.out.println("Answer is just around the corner");
  }

}
