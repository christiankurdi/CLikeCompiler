/**
 *
 * @author Christian Kurdi
 */
package compiler.ast;

public class StringExpression extends Expression {

  private String literal;

  public StringExpression(String literal) {

    this.literal = literal;
  }

  public String getLiteral() {

    return literal;
  }

  @Override
  public void print(String indent) {

    System.out.println(indent + "String-Literal(" + literal + ")");
  }
}
