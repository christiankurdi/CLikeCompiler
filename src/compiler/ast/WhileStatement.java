/**
 *
 * @author Essa Imhmed
 * Not authored or modified by the student.
 */
package compiler.ast;

import java.util.List;

public class WhileStatement extends Statement {

  private Expression condition;
  private List<Statement> body;

  public WhileStatement(Expression condition, List<Statement> body) {

    this.condition = condition;
    this.body = body;
  }

  public Expression getCondition() {

    return condition;
  }

  public List<Statement> getBody() {

    return body;
  }

  @Override
  public void print(String indent) {

    System.out.println(indent + "While");

    condition.print(indent + " ");

    for (Statement stmt : body) {

      stmt.print(indent + " ");
    }
  }
}
