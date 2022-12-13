package calculator;

/**
 * The purpose of the CalcCOntroller is to create a view and model and adds itself as an observer to
 * the view that changes can be observed. adapted from dave's code in MVC-separated found in
 * https://moodle.royalholloway.ac.uk/course/view.php?id=1470&sectionid=141860 File name: $HeadURL:
 * https://svn.cs.rhul.ac.uk/personal/dave/CS2800Examples/MVC-separated/trunk/src/main/java/calculator/cs2800/Controller.java
 * $
 * 
 * @author dave adapted by Zayn Rashid
 *
 */
public class CalcController {
  CalcModel model;
  ViewInterface view;
  boolean isInfix = true;

  /**
   * constructor for CalcModel.
   */
  public CalcController() {
    model = new CalcModel();
  }

  /**
   * constructor for the ViewInterface and CalcModel.
   * 
   * @param view is what allows us to call ViewInterface
   */
  public CalcController(ViewInterface view) {
    model = new CalcModel();
    this.view = view;
    try {
      view(view);
    } catch (BadTypeException | InvalidExpressionException e) {
      // TODO Auto-generated catch block
      e.printStackTrace();
    }
  }

  /**
   * This method handles the result of the expression being calculated.
   * 
   * @throws BadTypeException when the type is invalid.
   * @throws InvalidExpressionException when the expression is invalid.
   */
  public void calculate() throws BadTypeException, InvalidExpressionException {
    float result = model.evaluate(view.getExpression(), isInfix);
    view.setAnswer(Float.toString(result));
  }

  /**
   * This method tells the user what type the calculator is currently using.
   * 
   * @param type which is being compared to the calculator type reverse polish.
   * @throws BadTypeException when the type is invalid.
   * @throws InvalidExpressionException when the expression is invalid.
   */
  public void expressionType(OpType type) throws BadTypeException, InvalidExpressionException {
    view.setAnswer("The type has now changed to " + type);
    if (type.equals(OpType.INFIX)) {
      isInfix = true;
    } else {
      isInfix = false;
    }
  }

  /**
   * This method interacts with the current view being shown.
   * 
   * @param myView is the view which will be shown.
   * @throws BadTypeException when the type is invalid.
   * @throws InvalidExpressionException when the expression is invalid.
   */
  public void view(ViewInterface myView) throws BadTypeException, InvalidExpressionException {
    view = myView;
    myView.addCalcObserver(() -> {
      try {
        calculate();
      } catch (BadTypeException | InvalidExpressionException e) {
        view.setAnswer("Invalid");
      }
    });
    myView.addTypeObserver(t -> {
      try {
        expressionType(t);
      } catch (BadTypeException | InvalidExpressionException e) {
        view.setAnswer("Invalid");
      }
    });
  }
}
