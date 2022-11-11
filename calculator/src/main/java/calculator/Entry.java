package calculator;

/**
 * Encapsulates calculator variables.
 * 
 * @author Zayn Rashid
 *
 */

public class Entry {

  private float number;
  private Symbol other;
  private String str;
  private Type type;

  /**
   * Constructor for the object float value and assigns it the enum Type.NUMBER.
   * 
   * @param value being assigned the enum number.
   */

  public Entry(float value) {
    this.number = value;
    this.type = Type.NUMBER;
  }

  /**
   * Constructor for the object Symbol which and assigns it the enum Type.SYMBOL.
   * 
   * @param which being assigned the enum symbol.
   */

  public Entry(Symbol which) {
    this.other = which;
    this.type = Type.SYMBOL;
  }

  /**
   * Constructor for the object String string and assigns it the enum Type.STRING.
   * 
   * @param string being assigned the enum string.
   */

  public Entry(String string) {
    this.str = string;
    this.type = Type.STRING;
  }

  /**
   * Constructor for the enum INVALID if the type inputed is invalid.
   * 
   */
  public Entry() {
    this.type = Type.INVALID;
  }

  /**
   * method returns the type of an object from Type.
   * 
   * @return type returns the object type.
   */

  public Type getType() {
    return type;
  }

  /**
   * Method returns the type string of an object.
   * 
   * @return str which is the string of an object.
   * @throws BadTypeException thrown when there is a bad type exception when wrong type is used.
   */
  public String getString() throws BadTypeException {
    if (!this.type.equals(Type.STRING)) {
      throw new BadTypeException("Wrong type, you need to use a String");
    }
    return str;
  }

  /**
   * Method returns the type symbol of an object.
   * 
   * @return other which is the symbol of an object.
   * @throws BadTypeException thrown when there is a bad type exception when wrong type is used.
   */

  public Symbol getSymbol() throws BadTypeException {
    if (!this.type.equals(Type.SYMBOL)) {
      throw new BadTypeException("Wrong type, you need to use a Symbol");
    }
    return other;
  }

  /**
   * Method returns the type number of an object.
   * 
   * @return number which is the numbers in an object.
   * @throws BadTypeException thrown when there is a bad type exception when wrong type is used.
   */

  public float getValue() throws BadTypeException {
    if (!this.type.equals(Type.NUMBER)) {
      throw new BadTypeException("Wrong Type, you need to use a Number");
    }
    return number;
  }


  @Override
  public String toString() {
    if (this.type == Type.STRING) {
      return "String: " + this.str;
    } else if (this.type == Type.SYMBOL) {
      return "Symbol: " + this.other.toString();
    } else if (this.type == Type.NUMBER) {
      return "Number: " + this.number;
    }
    return Type.INVALID.toString();

  }

  @Override
  public int hashCode() {
    int hash = 89;
    if (this.type.equals(Type.STRING)) {
      hash = 73 * hash + (this.str.hashCode());
    } else if (this.type.equals(Type.SYMBOL)) {
      hash = 73 * hash + (this.other.hashCode());
    } else if (this.type.equals(Type.NUMBER)) {
      hash = 73 * hash + ((int) this.number);
    }
    return hash;
  }

  @Override
  public boolean equals(Object obj) {
    if (obj == this) {
      return true;
    }
    if (obj == null) {
      return false;
    }
    if (getClass() != obj.getClass()) {
      return false;
    }
    int obj1 = obj.hashCode();
    int obj2 = this.hashCode();
    if (obj1 == obj2) {
      return true;
    }
    return false;
  }


}
