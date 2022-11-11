package calculator;

/**
 * Type is the list of types of value that an Entry can represent.
 * 
 * @author Zayn Rashid
 *
 */

public enum Type {
  NUMBER("Number"), SYMBOL("Symbol"), STRING("String"), INVALID("Invalid");

  /**
   * constructor for type.
   * 
   * @param type type being set in constructor.
   */
  private Type(String type) {
    this.type = type;
  }

  /**
   * sets type to private.
   */
  private String type;

  @Override
  public String toString() {
    return this.type;
  }
}

