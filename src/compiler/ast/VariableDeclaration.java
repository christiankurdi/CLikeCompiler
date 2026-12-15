/**
 *
 * @author Essa Imhmed
 * Not authored or modified by the student.
 */
package compiler.ast;

public class VariableDeclaration extends Statement {

  private String name;
  private String type;

  public VariableDeclaration(String name, String type) {

    this.name = name;
    this.type = type;
  }

  public String getName() {

    return name;
  }

  public String getType() {

    return type;
  }

  @Override
  public void print(String indent) {

    System.out.println(indent + "Declaration(" + type + " " + name + ")");
  }
}
