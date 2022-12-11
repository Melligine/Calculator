package calculator;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * Driver is what actually allows the program to run.
 * @author Zayn Rashid
 *
 */
public class Driver extends Application {
  
  /**
   * main is actually what runs the the calculator.
   * @param args is the argument passed in when the program is called.
   */
  public static void main(String[] args) {
    launch(args);

  }

  @Override
  public void start(Stage primaryStage) throws Exception {
    Pane pane = FXMLLoader.load(getClass().getResource("GUIView.fxml"));
    Scene scene = new Scene(pane, 430, 218);
    primaryStage.setScene(scene);
    primaryStage.show();

  }


}
