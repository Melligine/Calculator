package calculator;

import java.util.function.Consumer;
import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * GuiView controls what happens in the GUI as well as being responsible for creating it.
 * The code was adapted from Dave's code in MVC-Separated in https://moodle.royalholloway.ac.uk/course/view.php?id=1470&sectionid=141860.
 * File name: $HeadURL: https://svn.cs.rhul.ac.uk/personal/dave/CS2800Examples/MVC-separated/trunk/src/main/java/calculator/cs2800/JavafxView.java $
 * @author Zayn Rashid
 *
 */
public class GuiView extends Application implements ViewInterface {
  
  private volatile static GuiView instance = null;

  @FXML
  void initialize() {
    instance = this;
  }

  public synchronized static GuiView getInstance() {
    System.out.println("inside Get instance");
    if (instance == null) {
      new Thread(() -> Application.launch(GuiView.class)).start();
      System.out.println("aaaaaaaaaa");
      while (instance == null) {
      }
    }

    return instance;
  }
  
  public String getExpression() {
    return expressionTextBox.getText();
  }

  public void setAnswer(String answer) {
    answerTextBox.setText(answer);
  }

  public void addCalcObserver(Observer observer) {
    calculateButton.setOnAction(event -> observer.tellObserver());
    System.out.println("hell33333333o");
    
  }

  public void addTypeObserver(Consumer<OpType> consumer) {
    reversePolishButton.setOnAction(event -> {
      if (reversePolishButton.isSelected()) {
        consumer.accept(OpType.REVPOLISH);
      } else {
        consumer.accept(OpType.INFIX);
      }
    });
    
  }

    @FXML
    private Label answerText;

    @FXML
    private Label answerTextBox;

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
    private Button resetButton;

    @FXML
    private RadioButton reversePolishButton;

  @Override
    public void start(Stage primaryStage) throws Exception {
    Pane pane = FXMLLoader.load(getClass().getResource("GUIView.fxml"));
    Scene scene = new Scene(pane, 430, 218);
    primaryStage.setScene(scene);
    primaryStage.show();
      
  }

}
