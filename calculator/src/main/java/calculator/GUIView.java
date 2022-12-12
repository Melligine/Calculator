package calculator;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;

/**
 * GuiView controls what happens in the GUI as well as being responsible for creating it.
 * @author Zayn Rashid
 *
 */
public class GuiView {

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

}
