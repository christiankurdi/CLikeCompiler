/**
 *
 * @author Essa Imhmed
 * Not authored or modified by the student.
 */
package compiler.ast;

public class BooleanExpression extends Expression {

  private boolean value;

  public BooleanExpression(boolean value) {

    this.value = value;
  }

  public boolean getValue() {

    return value;
  }

  @Override
  public void print(String indent) {

    System.out.println(indent + "Boolean(" + value + ")");
  }
}
