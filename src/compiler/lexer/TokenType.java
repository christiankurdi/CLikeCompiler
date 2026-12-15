/**
 * Defines a set of token types that the compiler recognises.
 *
 * @author Essa Imhmed & Christian Kurdi
 */

package compiler.lexer;

public enum TokenType {

  // Keywords
  INT,//Done
  STRING,//Done
  BOOLEAN,//Done
  IF,//Done
  ELSE,//Done
  WHILE,//Done
  FOR,//DOne
  PRINT,//Done
  TRUE,//Done
  FALSE,//Done

  // Functions
  FUNCTION,//Done
  RETURN,//Done

  // Identifiers and literals
  IDENTIFIER,//Done
  NUMBER,//Done
  STRING_LITERAL,//Done last

  // Operators
  PLUS,//Done
  MINUS,//Done
  MULTIPLY,//DOne
  DIVIDE,//Done
  ASSIGN,//Done

  GREATER,//Done
  LESS,//Done
  GREATER_EQUAL,//Done
  LESS_EQUAL,//Done
  EQUAL_EQUAL,//Done
  NOT_EQUAL,//Done

  // Delimiters
  LEFT_PAREN,//Done
  RIGHT_PAREN,//Done
  LEFT_BRACE,//Done
  RIGHT_BRACE,//Done
  SEMICOLON,//Done
  COMMA,//Done

  // Special token
  EOF
}
