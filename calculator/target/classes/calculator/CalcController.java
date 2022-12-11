package calculator;

/**
 * The purpose of the CalcCOntroller is to create a view and model and 
 * adds itself as an observer to the view that changes can be
 * observed.
 * @author Zayn Rashid
 *
 */
public class CalcController {
  CalcModel model = new CalcModel();
  ViewInterface view;
  boolean isInfix;
  
  private void calculate() throws BadTypeException, InvalidExpressionException {
    float result = model.evaluate(view.getExpression(), isInfix);
    view.setAnswer(Float.toString(result));
  }
}