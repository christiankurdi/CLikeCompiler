/**
 *
 * @author Essa Imhmed & Christian Kurdi
 */
package compiler.parser;

import compiler.ast.*;
import compiler.lexer.*;
import java.util.ArrayList;
import java.util.List;

public class Parser {

  private List<Token> tokens;

  private int current;

  public Parser(List<Token> tokens) {

    this.tokens = tokens;
    this.current = 0;
  }

  public ProgramNode parse() {

    ProgramNode program = new ProgramNode();

    while (!isAtEnd()) {

      program.addStatement(statement());
    }

    return program;
  }

  //Method for statement rule
  private Statement statement() {

    //Handle declaration
    if (match(TokenType.INT, TokenType.BOOLEAN, TokenType.STRING)) {
      return declaration();
    }

    //Handle if
    if (match(TokenType.IF)){
      return ifStatement();
    }

    //Handle while
    if (match(TokenType.WHILE)){
      return whileStatement();
    }
    
    //Handle print
    if (match(TokenType.PRINT)){
      return printStatement();
    }
    
    //Handle assignment statements
    if (match(TokenType.IDENTIFIER)){
      return assignment();
    }

    //Otherwise it is invalid syntax
    throw new RuntimeException("Invalid Statement at token: " + peek().getType() + " (" + peek().getLexeme() + ") at line " + peek().getLine() + " column " + peek().getColumn());
  }


private Statement printStatement() {

    //"print" is already consumed, move to expression
    consume(TokenType.LEFT_PAREN, "Expected '(' at line " + peek().getLine() + " column " + peek().getColumn());
    Expression expression = expression();
    consume(TokenType.RIGHT_PAREN, "Expected ')' at line " + peek().getLine() + " column " + peek().getColumn());
    consume(TokenType.SEMICOLON, "Expected ';' at line " + peek().getLine() + " column " + peek().getColumn());


    return new PrintStatement(expression);
}

private Statement ifStatement() {
    
    //"if" is already consumed, move to condition
    consume(TokenType.LEFT_PAREN, "Expected '(' at line " + peek().getLine() + " column " + peek().getColumn());
    Expression condition = expression();
    consume(TokenType.RIGHT_PAREN, "Expected ')' at line " + peek().getLine() + " column " + peek().getColumn());
    consume(TokenType.LEFT_BRACE, "Expected '{' at line " + peek().getLine() + " column " + peek().getColumn());

    //Handle statement list
    List<Statement> body = new ArrayList<>();
    while (peek().getType() != TokenType.RIGHT_BRACE){//While the next token type is not the right brace
      body.add(statement());
    }
    consume(TokenType.RIGHT_BRACE, "Expected '}' at line " + peek().getLine() + " column " + peek().getColumn());

    //Handle else
    if (match(TokenType.ELSE)){
        //"else" is already consumed, move to statements
      consume(TokenType.LEFT_BRACE, "Expected '{' at line " + peek().getLine() + " column " + peek().getColumn());

      //Handle statement list
      List<Statement> else_body = new ArrayList<>();
      while (peek().getType() != TokenType.RIGHT_BRACE){//While the next token type is not the right brace
        else_body.add(statement());
      }
      consume(TokenType.RIGHT_BRACE, "Expected '}' at line " + peek().getLine() + " column " + peek().getColumn());

      return new IfStatement(condition, body, else_body);//If with an else statement
    }


    return new IfStatement(condition, body, null);//only an if statement

}


private Statement whileStatement() {
    
    //"while" is already consumed, move to condition
    consume(TokenType.LEFT_PAREN, "Expected '(' at line " + peek().getLine() + " column " + peek().getColumn());
    Expression condition = expression();
    consume(TokenType.RIGHT_PAREN, "Expected ')' at line " + peek().getLine() + " column " + peek().getColumn());
    consume(TokenType.LEFT_BRACE, "Expected '{' at line " + peek().getLine() + " column " + peek().getColumn());

    //Handle Statement list
    List<Statement> body = new ArrayList<>();
    while (peek().getType() != TokenType.RIGHT_BRACE){//While the next token type is not the right brace
      body.add(statement());
    }
    consume(TokenType.RIGHT_BRACE, "Expected '}' at line " + peek().getLine() + " column " + peek().getColumn());


    return new WhileStatement(condition, body);
}

private Statement assignment() {

    
    //Identifier already consumed, need name
    String name = previous().getLexeme();

    consume(TokenType.ASSIGN, "Expected '=' at line " + peek().getLine() + " column " + peek().getColumn());
    Expression expression = expression();
    consume(TokenType.SEMICOLON, "Expected ';' at line " + peek().getLine() + " column " + peek().getColumn());


    return new AssignmentStatement(name, expression);

}

/*
 * Example provided for the CFG assignment.
 * Use this method as a guide when implementing
 * the remaining statement-parsing methods.
 */
  private Statement declaration() {

    Token type = previous();

    Token name = consume(TokenType.IDENTIFIER, "Expected variable name at line " + peek().getLine() + " column " + peek().getColumn());

    consume(TokenType.SEMICOLON, "Expected ';' at line " + peek().getLine() + " column " + peek().getColumn());

    return new VariableDeclaration(name.getLexeme(), type.getLexeme());
  }


private Expression expression() {

    /*
     * Parse the first term of the expression.
     * term() parses multiplication and division before returning,
     * so these operators have higher precedence than + and -.
     *
     * Example: 5 + 3 - 2
     * Initially: expr = NumberExpression(5)
     */
    Expression expr = term();

    while (match(
        TokenType.PLUS,
        TokenType.MINUS,
        TokenType.GREATER,
        TokenType.LESS,
        TokenType.EQUAL_EQUAL,
        TokenType.NOT_EQUAL)) {

      // match() consumes the operator, so previous() retrieves it.
      Token operator = previous();

      /*
       * Parse the next term as the right operand.
       *
       * Example: 5 + 3 - 2
       * First iteration:  operator = "+"
       *                    right = NumberExpression(3)
       *
       * Second iteration: operator = "-"
       *                    right = NumberExpression(2)
       */
      Expression right = term();

      /*
       * Build a BinaryExpression using:
       *   - expr: the expression parsed so far (left operand)
       *   - operator: the current operator
       *   - right: the newly parsed right operand
       *
       * First iteration:
       *   expr = BinaryExpression(5, "+", 3)
       *
       * Second iteration:
       *   expr = BinaryExpression(
       *       BinaryExpression(5, "+", 3), "-", 2)
       *
       * Updating expr allows the next operator to use the
       * entire expression built so far as its left operand.
       */
      expr = new BinaryExpression(expr, operator.getLexeme(), right);
    }

    // Return the complete expression tree.
    return expr;
}


  private Expression term() {

    /*
     * Parse the first factor.
     * factor() handles a single number, Boolean value, or variable.
     *
     * Example: 3 * 2
     * Initially: expr = NumberExpression(3)
     */
    Expression expr = factor();

    /*
     * Continue while the next token is * or /.
     * This allows multiplication and division to be grouped
     * into a single expression before returning to expression().
     */
    while (match(TokenType.MULTIPLY, TokenType.DIVIDE)) {

      // match() consumes the operator; previous() retrieves it.
      Token operator = previous();

      /*
       * Parse the next factor as the right operand.
       *
       * Example: 3 * 2
       * operator = "*"
       * right = NumberExpression(2)
       */
      Expression right = factor();

      /*
       * Build a binary expression:
       *   left operand = expr (the expression built so far)
       *   operator     = * or /
       *   right operand = right
       *
       * Example:
       *   expr = BinaryExpression(3, "*", 2)
       *
       * Update expr so it can be used as the left operand
       * if another * or / operator follows.
       */
      expr = new BinaryExpression(expr, operator.getLexeme(), right);
    }

    // Return the complete term.
    return expr;
  }

  private Expression factor() {

    /*
     * If the next token is a number, consume it and create
     * a NumberExpression containing its integer value.
     *
     * Example: token "25"
     * Returns: NumberExpression(25)
     */
    if (match(TokenType.NUMBER)) {
      return new NumberExpression(Integer.parseInt(previous().getLexeme()));
    }

    /*
     * If the next token is the Boolean keyword true,
     * create a BooleanExpression containing true.
     *
     * Example: token "true"
     * Returns: BooleanExpression(true)
     */
    if (match(TokenType.TRUE)) {
      return new BooleanExpression(true);
    }

    /*
     * If the next token is the Boolean keyword false,
     * create a BooleanExpression containing false.
     *
     * Example: token "false"
     * Returns: BooleanExpression(false)
     */
    if (match(TokenType.FALSE)) {
      return new BooleanExpression(false);
    }

    /*
    * If next token is a string literal,
    * create a StringExpression containing the string literal
    */
   if (match(TokenType.STRING_LITERAL)){
    return new StringExpression(previous().getLexeme());
   }

    /*
     * If the next token is an identifier, create a
     * VariableExpression containing the variable's name.
     *
     * Example: token "score"
     * Returns: VariableExpression("score")
     */
    if (match(TokenType.IDENTIFIER)) {
      return new VariableExpression(previous().getLexeme());
    }

    if (match(TokenType.LEFT_PAREN)){
      //Left parenthesis already consumed
      Expression expr = expression();
      if(!match(TokenType.RIGHT_PAREN)){
        throw new RuntimeException("Expected ')' after expression at line " + peek().getLine() + " column " + peek().getColumn());
      }

      return expr;
    }

    /*
     * If the next token is none of the supported types,
     * the parser cannot recognize it as a valid factor.
     */
    throw new RuntimeException("Invalid expression at " + peek().getType() + " (" + peek().getLexeme() + ") at line " + peek().getLine() + " column " + peek().getColumn() );
  }

  private boolean match(TokenType... types) {

    for (TokenType type : types) {

      if (check(type)) {

        advance();

        return true;
      }
    }

    return false;
  }

  private Token consume(TokenType type, String message) {

    if (check(type)) {

      return advance();
    }

    throw new RuntimeException(message);
  }

  private boolean check(TokenType type) {

    if (isAtEnd()) return false;

    return peek().getType() == type;
  }

  private Token advance() {

    if (!isAtEnd()) current++;

    return previous();
  }

  private boolean isAtEnd() {

    return peek().getType() == TokenType.EOF;
  }

  private Token peek() {

    return tokens.get(current);
  }

  private Token previous() {

    return tokens.get(current - 1);
  }
}
