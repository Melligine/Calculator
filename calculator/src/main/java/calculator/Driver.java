package calculator;

/**
 * Driver is what actually allows the program to run. this Driver class was adapted from dave's code
 * in MVC-separated found in
 * https://moodle.royalholloway.ac.uk/course/view.php?id=1470&sectionid=141860 File name: $HeadURL:
 * https://svn.cs.rhul.ac.uk/personal/dave/CS2800Examples/MVC-separated/trunk/src/main/java/calculator/cs2800/Driver.java
 * $
 * 
 * @author dave adapted by Zayn Rashid
 *
 */
public class Driver {

  /**
   * main is actually what runs the the calculator.
   * 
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
