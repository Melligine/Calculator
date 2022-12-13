package calculator;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * A class used as an way to bootstrap the JavaFX framework. This code was adapted from dave's code
 * in MVC-separated found at
 * https://moodle.royalholloway.ac.uk/course/view.php?id=1470&sectionid=141860 File name: $HeadURL:
 * https://svn.cs.rhul.ac.uk/personal/dave/CS2800Examples/MVC-separated/trunk/src/main/java/calculator/cs2800/Launcher.java
 * $
 * 
 * @author dave adapted by Zayn Rashid
 *
 */
public class Launcher extends Application {

  /**
   * Used to pass information into main since JavaFX requires a specified signature for main the
   * method.
   */
  private static CalcController controller;

  /**
   * The entry point to begin the JavaFX framework.
   * 
   * @param c the controller that needs to be notified once the View is created
   * @param args the arguments to actual main method in the Driver
   */
  public static void startJavaFX(CalcController c, String[] args) {
    controller = c;
    Application.launch(args);
  }

  /**
   * A callback for JavaFX when the toolkit is initialised. Used to instantiate the scene, create
   * the View and get the CSS.
   * 
   * @param primaryStage the stage to attach the newly create scene.
   */
  @Override
  public void start(Stage primaryStage) throws Exception {
    FXMLLoader loader;

    loader = new FXMLLoader(Driver.class.getResource("GUIView.fxml"));

    Scene scene = null;
    try {
      scene = new Scene(loader.load(), 430, 218);
    } catch (IOException e) {
      e.printStackTrace();
    }

    controller.view(loader.getController());
    scene.getStylesheets().add(getClass().getResource("GUIView.css").toExternalForm());
    primaryStage.setResizable(false);
    primaryStage.setScene(scene);
    primaryStage.show();
  }
}
