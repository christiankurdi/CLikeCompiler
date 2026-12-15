/**
 *
 * @author Essa Imhmed
 * Not authored or modified by the student.
 */
package compiler.ast;

import java.util.List;

public class IfStatement extends Statement {

  private Expression condition;
  private List<Statement> body;
  private List<Statement> else_body;

  public IfStatement(Expression condition, List<Statement> body, List<Statement> else_body) {

    this.condition = condition;
    this.body = body;
    this.else_body = else_body;
  }

  public Expression getCondition() {

    return condition;
  }

  public List<Statement> getBody() {

    return body;
  }

  public List<Statement> getElseBody() {

    return else_body;
  }

  @Override
  public void print(String indent) {

    System.out.println(indent + "If");

    condition.print(indent + "  ");

    for (Statement stmt : body) {

      stmt.print(indent + "  ");
    }

    if(else_body != null){
      System.out.println(indent + "Else");

      for (Statement stmt : else_body){
        stmt.print(indent + "  ");
      }
    }
  }
}
