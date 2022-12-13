package calculator;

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
    
    if (System.console() != null) {
      AsciiView v = new AsciiView();
      new CalcController(v);
      v.menu();
    } else {
      Launcher.startJavaFX(new CalcController(), args);
    }
    
  }


}
