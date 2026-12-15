/**
 *
 * @author Essa Imhmed
 * Not authored or modified by the student.
 */
package compiler.ast;

public class BinaryExpression extends Expression {

  private Expression left;

  private String operator;

  private Expression right;

  public BinaryExpression(Expression left, String operator, Expression right) {

    this.left = left;
    this.operator = operator;
    this.right = right;
  }

  public Expression getLeft() {

    return left;
  }

  public Expression getRight() {

    return right;
  }

  public String getOperator() {

    return operator;
  }

  @Override
  public void print(String indent) {

    System.out.println(indent + "Binary(" + operator + ")");

    left.print(indent + "  ");

    right.print(indent + "  ");
  }
}
