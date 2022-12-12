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
public class Driver {
  
  /**
   * main is actually what runs the the calculator.
   * @param args is the argument passed in when the program is called.
   */
  public static void main(String[] args) {
    
    System.out.println("hello");
    ViewInterface view;
    view = GuiView.getInstance();
    System.out.println("hello");

    CalcModel model = new CalcModel();
   
    new CalcController(model, view);
  }


}
