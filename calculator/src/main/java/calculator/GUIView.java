package calculator;

import java.util.function.Consumer;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;

/**
 * GuiView controls what happens in the GUI as well as being responsible for creating it. The code
 * was adapted from Dave's code in MVC-Separated in
 * https://moodle.royalholloway.ac.uk/course/view.php?id=1470&sectionid=141860. File name: $HeadURL:
 * https://svn.cs.rhul.ac.uk/personal/dave/CS2800Examples/MVC-separated/trunk/src/main/java/calculator/cs2800/JavafxView.java
 * $
 * 
 * @author dave adapted by Zayn Rashid
 */

public class GuiView implements ViewInterface {

  @FXML
  private Label answerText;

  @FXML
  private TextField answerTextBox;

  @FXML
  private BorderPane borderPane;

  @FXML
  private Label calcTitle;

  @FXML
  private Button calculateButton;

  @FXML
  private ToggleGroup calculatorType;

  @FXML
  private Label expressionText;

  @FXML
  private TextField expressionTextBox;

  @FXML
  private RadioButton infixButton;

  @FXML
  private Pane mainPane;

  @FXML
  private RadioButton reversePolishButton;

  /**
   * This method takes the expression typed into the text box and returns it so it can be 
   * calculated.
   */
  @Override
  public String getExpression() {
    return expressionTextBox.getText();
  }

  /**
  * This method sets the answer on the Guiview.
  */
  @Override
  public void setAnswer(String answer) {
    answerTextBox.setText(answer);
  }

  /**
   * When the button is pressed it will tell the Observer.
   */
  @Override
  public void addCalcObserver(Observer calc) {
    calculateButton.setOnAction(new EventHandler<ActionEvent>() {

      @Override
      public void handle(ActionEvent event) {
        calc.tellObserver();
      }
    });
  }

  /**
   * This method is what allows you to switch between calculator types as well as telling you.
   */
  @Override
  public void addTypeObserver(Consumer<OpType> consumer) {
    this.calculatorType.selectedToggleProperty().addListener(new ChangeListener<Toggle>() {
      @Override
      public void changed(ObservableValue<? extends Toggle> observable, Toggle from, Toggle to) {
        consumer.accept(to == infixButton ? OpType.INFIX : OpType.REVPOLISH);
      }
    });
  }

}
