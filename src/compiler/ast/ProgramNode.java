/**
 *
 * @author Essa Imhmed
 * Not authored or modified by the student.
 */
package compiler.ast;

import java.util.ArrayList;
import java.util.List;

public class ProgramNode extends ASTNode {

  private List<Statement> statements;

  public ProgramNode() {

    statements = new ArrayList<>();
  }

  public void addStatement(Statement statement) {

    statements.add(statement);
  }

  public List<Statement> getStatements() {
    return statements;
  }

  @Override
  public void print(String indent) {

    System.out.println(indent + "Program");

    for (Statement stmt : statements) {

      stmt.print(indent + "  ");
    }
  }
}
