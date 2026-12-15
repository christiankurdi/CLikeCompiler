/**
 *
 * @author Essa Imhmed
 * Not authored or modified by the student.
 */
package compiler.ast;

public class NumberExpression extends Expression {

  private int value;

  public NumberExpression(int value) {

    this.value = value;
  }

  public int getValue() {

    return value;
  }

  @Override
  public void print(String indent) {

    System.out.println(indent + "Number(" + value + ")");
  }
}
