/**
 *
 * @author Essa Imhmed
 * Not authored or modified by the student.
 */
package compiler.ast;

public class AssignmentStatement extends Statement {

  private String variable;

  private Expression expression;

  public AssignmentStatement(String variable, Expression expression) {

    this.variable = variable;

    this.expression = expression;
  }

  public String getVariable() {

    return variable;
  }

  public Expression getExpression() {

    return expression;
  }

  @Override
  public void print(String indent) {

    System.out.println(indent + "Assignment(" + variable + ")");

    expression.print(indent + "  ");
  }
}
