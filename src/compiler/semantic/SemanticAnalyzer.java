/**
 *
 * @author Essa Imhmed & Christian Kurdi
 */
package compiler.semantic;

import compiler.ast.*;

import java.util.Arrays;

public class SemanticAnalyzer {

  private SymbolTable table;

  public SemanticAnalyzer() {

    table = new SymbolTable();
  }

  public void analyze(ProgramNode program) {

    for (Statement statement : program.getStatements()) {

      analyzeStatement(statement);
    }

    System.out.println("Semantic analysis completed.");
  }

  private void analyzeStatement(Statement statement) {

    if (statement instanceof VariableDeclaration) {

      VariableDeclaration declaration = (VariableDeclaration) statement;

      Type variableType;

      if (declaration.getType().equals("int")) {

        variableType = Type.INT;

      } else {

        variableType = Type.BOOLEAN;
      }

      Symbol symbol = new Symbol(declaration.getName(), variableType);

      table.define(symbol);

    } else if (statement instanceof AssignmentStatement) {

      AssignmentStatement assignment = (AssignmentStatement) statement;

      String name = assignment.getVariable();
      Symbol symbol = table.lookup(assignment.getVariable());

      if (symbol == null) {

        throw new RuntimeException("Semantic Error: Variable '" + name + "' is not declared");
      }

      Type expressionType = checkExpression(assignment.getExpression());

      if (symbol.getType() != expressionType) {

        throw new RuntimeException(
            "Type Error: Cannot assign " + expressionType + " to " + symbol.getType());
      }

    } else if (statement instanceof IfStatement) {

      IfStatement ifStatement = (IfStatement) statement;

      Type conditionType = checkExpression(ifStatement.getCondition());

      if (conditionType != Type.BOOLEAN) {

        throw new RuntimeException("Type Error: " + "If condition must be BOOLEAN");
      }

      for (Statement stmt : ifStatement.getBody()) {

        analyzeStatement(stmt);
      }

    } else if (statement instanceof WhileStatement) {

      WhileStatement whileStatement = (WhileStatement) statement;

      Type conditionType = checkExpression(whileStatement.getCondition());

      if (conditionType != Type.BOOLEAN) {

        throw new RuntimeException("Type Error: " + "While condition must be BOOLEAN");
      }

      for (Statement stmt : whileStatement.getBody()) {

        analyzeStatement(stmt);
      }
    }
  }

  private Type checkExpression(Expression expression) {

    if(expression instanceof NumberExpression){
      return Type.INT;
    }

    if(expression instanceof BooleanExpression){
      return Type.BOOLEAN;
    }

    if(expression instanceof VariableExpression){
      VariableExpression vExpression = (VariableExpression) expression;
      Symbol symbol = table.lookup(vExpression.getName());//Lookup variable in symbol table to make sure it exists

      if(symbol != null){
        return symbol.getType();
      }else{
        throw new RuntimeException("Semantic Error: Variable is not declared");
      }
    }

    if(expression instanceof BinaryExpression){
      BinaryExpression bExpression = (BinaryExpression) expression;
      Type leftType = checkExpression(bExpression.getLeft());//Recursive call to check left side of expression
      String operator = bExpression.getOperator();
      Type rightType = checkExpression(bExpression.getRight());//Recursive call to check right side of expression

      String[] bOperators = {"==", "!="};
      String[] cOperators = {"<", ">", "<=", ">="};
      String[] iOperators = {"+", "-", "*", "/"};

      if(leftType == rightType && Arrays.asList(bOperators).contains(operator)){//Equality
        return Type.BOOLEAN;

      }else if(leftType == Type.INT && rightType == Type.INT && Arrays.asList(cOperators).contains(operator)){//Comparison
        return Type.BOOLEAN;

      }else if(leftType == Type.INT && rightType == Type.INT && Arrays.asList(iOperators).contains(operator)){//Arithmetic
        return Type.INT;

      }else{
        throw new RuntimeException("Semantic Error: Expression cannot have " + leftType + operator + rightType);
      }
    }
    throw new RuntimeException("Semantic Error: Unknown Expression");
  }
}
