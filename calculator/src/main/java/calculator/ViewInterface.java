package calculator;

import java.util.function.Consumer;

/**
 * This class contains the interface which creates a relationship between both GuiView and
 * AsciiView.
 * 
 * @author Zayn Rashid
 *
 */
public interface ViewInterface {

  /**
   * Takes the users input and returns it as a string.
   * 
   * @return The expression from the user.
   */
  public String getExpression();

  /**
   * setAnswer returns the answer of the user as a string.
   * 
   * @param answer which is the result of the expression.
   */
  public void setAnswer(String answer);

  /**
   * addCalcObserver is used in the controller to observe the calculation.
   * 
   * @param observer which is what does the observing.
   */
  public void addCalcObserver(Observer observer);

  /**
   * addTypeObserver is used in the controller to observe the type being change.
   * 
   * @param consumer which is what does the observing.
   */
  public void addTypeObserver(Consumer<OpType> consumer);
}
