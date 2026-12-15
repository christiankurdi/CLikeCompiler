/**
 *
 * @author Essa Imhmed
 * Not authored or modified by the student.
 */
package compiler.ast;

public class VariableExpression extends Expression {

  private String name;

  public VariableExpression(String name) {

    this.name = name;
  }

  public String getName() {

    return name;
  }

  @Override
  public void print(String indent) {

    System.out.println(indent + "Variable(" + name + ")");
  }
}
