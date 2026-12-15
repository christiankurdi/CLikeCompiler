/**
 *
 * @author Essa Imhmed
 * Not authored or modified by the student.
 */
package compiler.ast;

public class PrintStatement extends Statement {

  private Expression expression;

  public PrintStatement(Expression expression) {

    this.expression = expression;
  }

  public Expression getExpression() {

    return expression;
  }

  @Override
  public void print(String indent) {

    System.out.println(indent + "Print");

    expression.print(indent + "  ");
  }
}
