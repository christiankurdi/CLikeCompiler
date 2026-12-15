/**
 *
 * @author Essa Imhmed & Christian Kurdi
 */
package compiler.lexer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Performs lexical analysis of a CLike source program.
 *
 * The lexer reads the source program character by character and
 * converts the source code into a sequence of {@link Token} objects.
 * Each token identifies a meaningful lexical element of the CLike
 * programming language, such as a keyword, identifier, number,
 * operator, or delimiter.
 *
 * This class is provided as a template. Students are responsible
 * for completing the methods marked with TODO comments.
 *
 * @author Essa Imhmed
 */
public class Lexer {

  /*
   * The complete source program being analyzed.
   */
  private String source;

  /*
   * Index of the next character to be processed.
   */
  private int current;

  /*
   * Current line number in the source program.
   */
  private int line;

  /*
   * Current column number in the source program.
   */
  private int column;

  /*
   * Maps CLike keywords to their corresponding token types.
   */
  private Map<String, TokenType> keywords;

  /**
   * Creates a lexer for the given source program.
   *
   * @param source the CLike source program
   */
  public Lexer(String source) {

    this.source = source;
    this.current = 0;
    this.line = 1;
    this.column = 1;

    /*
     * The map contains the keywords supported by CLike.
     *
     * To add a new keyword:
     * 1. Add its TokenType to TokenType.java.
     * 2. Add the keyword and its TokenType to this map.
     */
    keywords = new HashMap<>();

    keywords.put("int", TokenType.INT);
    keywords.put("boolean", TokenType.BOOLEAN);
    keywords.put("if", TokenType.IF);
    keywords.put("else", TokenType.ELSE);
    keywords.put("while", TokenType.WHILE);
    keywords.put("print", TokenType.PRINT);
    keywords.put("true", TokenType.TRUE);
    keywords.put("false", TokenType.FALSE);
    keywords.put("for", TokenType.FOR);
    keywords.put("string", TokenType.STRING);
  }

  /**
   * Scans the entire source program and produces a list of tokens.
   *
   * The method repeatedly calls {@code scanToken()} until the
   * end of the source program is reached. An EOF token is then
   * added to indicate the end of the token stream.
   *
   * @return a list containing all tokens found in the source program
   */
  public List<Token> scanTokens() {

    List<Token> tokens = new ArrayList<>();

    /*
     * Keep scanning while there are characters remaining
     * in the source program.
     */
    while (!isAtEnd()) {
      scanToken(tokens);
    }

    /*
     * Every token stream should end with an EOF token.
     */
    tokens.add(new Token(TokenType.EOF, "", line, column));

    return tokens;
  }

  /**
   * Scans the next lexical unit from the source program.
   *
   * This is the main method of the lexer. It should examine
   * the next character and determine what type of token begins
   * at that position.
   *
   * The method should recognize:
   *
   * 
   *   Arithmetic operators: +, -, *, /
   *   Assignment operator: =
   *   Comparison operators: ==, !=
   *   Parentheses: ( and )
   *   Curly braces: { and }
   *   Semicolon: ;
   *   Comma: ,
   *   Whitespace and newlines
   *   Integer literals
   *   Identifiers and keywords
   * 
   *
   * Some tokens consist of more than one character. For example,
   * {@code ==} consists of two equal signs. The {@code match()}
   * method can be used to determine whether the next character
   * matches an expected character.
   *
   * @param tokens list to which recognized tokens should be added
   */
  private void scanToken(List<Token> tokens) {

    /*
     * Get the next character and move the current position forward.
     */
    char c = advance();

    /*
     * TODO:
     *
     * Determine which token begins with character c.
     *
     * You should use a switch statement or an equivalent
     * decision structure.
     *
     * Examples:
     *
     * '+'  -> PLUS
     * '-'  -> MINUS
     * '('  -> LEFT_PAREN
     * ')'  -> RIGHT_PAREN
     *
     * Characters such as '=' and '!' require additional
     * checking because they may form two-character operators:
     *
     * '=' followed by '=' -> EQUAL_EQUAL
     * '!' followed by '=' -> NOT_EQUAL
     *
     * If c is a digit, call number().
     *
     * If c is a letter, call identifier().
     *
     * Spaces and tabs should be ignored.
     *
     * A newline should increase the line number and reset
     * the column number appropriately.
     *
     * If c does not represent a valid CLike character,
     * report an appropriate lexical error.
     */

    char sign = '=';
    boolean check;
    int start;
    int count;

    switch(c){
      case ('+'):
        addToken(tokens, TokenType.PLUS, "+");
        this.column++;
        break;

      case ('-'):
        addToken(tokens, TokenType.MINUS, "-");
        this.column++;
        break;

      case ('*'):
        addToken(tokens, TokenType.MULTIPLY, "*");
        this.column++;
        break;

      case ('/'):
        addToken(tokens, TokenType.DIVIDE, "/");
        this.column++;
        break;

      case ('('):
        this.column = this.column -1;
        addToken(tokens, TokenType.LEFT_PAREN, "(");
        this.column = this.column +1;
        break;

      case (')'):
        addToken(tokens, TokenType.RIGHT_PAREN, ")");
        break;

      case ('{'):
        addToken(tokens, TokenType.LEFT_BRACE, "{");
        break;

      case ('}'):
        this.column--;
        addToken(tokens, TokenType.RIGHT_BRACE, "}");
        this.column++;
        break;

      case (';'):
        addToken(tokens, TokenType.SEMICOLON, ";");
        this.column++;
        break;

      case (','):
        addToken(tokens, TokenType.COMMA, ",");
        this.column++;
        break;

      case ('>'):
        //Check for additional =
        check = match(sign);
        if (check){
          //Handle comparison
          this.column--;
          addToken(tokens, TokenType.GREATER_EQUAL, ">=");
          this.column = this.column + 2;
        }else{
          //Handle asignment
          addToken(tokens, TokenType.GREATER, ">");
          this.column++;
        }
        break;

      case ('<'):
        //Check for additional =
        check = match(sign);
        if (check){
          //Handle comparison
          this.column--;
          addToken(tokens, TokenType.LESS_EQUAL, "<=");
          this.column = this.column + 2;
        }else{
          //Handle asignment
          addToken(tokens, TokenType.LESS, "<");
          this.column++;
        }
        break;
      
      case ('='):
        //Check for additional =
        check = match(sign);
        if (check){
          //Handle comparison
          this.column--;
          addToken(tokens, TokenType.EQUAL_EQUAL, "==");
          this.column++;

        }else{
          //Handle asignment
          addToken(tokens, TokenType.ASSIGN, "=");
          this.column++;
        }
        break;

      case ('!')://This should only be != if this runs, otherwise it's within a string for this language
        addToken(tokens, TokenType.NOT_EQUAL, "!=");
        advance();
        this.column++;
        
        break;

      case ('\"'):
        //Handle string literal part 1
        this.column++;//Move past "
        this.current++;//Move current to next position
        boolean check1 = true;
        start = this.current -1;
        count = 1;
        
        while(check1){
          char next_character = advance();
          count++;

          if(peek() == '\"'){//Terminate string at next quotation
            check1 = false;
          }
        }
        String newWord1 = source.substring(start, this.current);
        this.column = this.column - count;
        addToken(tokens, TokenType.STRING_LITERAL, newWord1);
        this.column = this.column + count;
        this.current++;//Move passed the final quote
        break;

      case ('\''):
        //Handle string literal part 2
        this.column++;//Move past '
        this.current++;//Move current to next position

        boolean check2 = true;
        start = this.current -1;
        count = 1;
        
        while(check2){
          char next_character = advance();
          count++;
          
          if(peek() == '\''){
            check2 = false;
          }
        }
        String newWord2 = source.substring(start, this.current);
        this.column = this.column - count;
        addToken(tokens, TokenType.STRING_LITERAL, newWord2);
        this.column = this.column + count;
        this.current++;//Move passed the final quote
        break;

      case ('\n')://Newline
        this.line++;
        this.column = 1;
        break;

      case ('\t')://Tabs
        break;

      case ('\r')://Skip
        break;
  

      case (' ')://Whitespace
        break;

      default:
        if (Character.isDigit(c)){//Numbers
          number(tokens);

        }else if (Character.isLetter(c)){//Words
          identifier(tokens);

        }else{
          System.out.printf("Error at line %d, column %d. Character: %s \n", this.line, this.column, c);
        }

        break;
    }
  }

  /**
   * Reads an integer literal from the source program.
   *
   * This method is called when the first character of a token
   * is a digit. It should continue reading consecutive digits
   * until a non-digit character or the end of the source is reached.
   *
   * For example:
   *
   * 
   * 123
   * 42
   * 1000
   * 
   *
   * The complete sequence of digits should become one
   * {@link TokenType#NUMBER} token.
   *
   * @param tokens list to which the resulting number token should be added
   */
  private void number(List<Token> tokens) {

    /*
     * TODO:
     *
     * Remember the position where the number begins.
     *
     * Continue advancing while the next character is a digit.
     *
     * Extract the complete number from the source using
     * source.substring(start, current).
     *
     * Add the number as a NUMBER token.
     */

    int start = this.current-1;
    int count = 1;

      //Loop through group
      while (Character.isDigit(peek())){
        char c = advance();
        count++;
      }

    String number = source.substring(start, this.current);
    this.column = this.column - count;
    addToken(tokens, TokenType.NUMBER, number);
    this.column = this.column + count-1;
  }

  /**
   * Reads an identifier or keyword from the source program.
   *
   * An identifier begins with a letter and may be followed by
   * letters, digits, or underscores.
   *
   * For example:
   *
   * 
   * count
   * total
   * student1
   * my_variable
   * 
   *
   * After reading the complete word, the method should determine
   * whether it is a reserved CLike keyword. The {@code keywords}
   * map can be used for this purpose.
   *
   * If the word is a keyword, create the corresponding keyword
   * token. Otherwise, create an IDENTIFIER token.
   *
   * @param tokens list to which the resulting token should be added
   */
  private void identifier(List<Token> tokens) {

    /*
     * TODO:
     *
     * Remember the position where the identifier begins.
     *
     * Continue advancing while the next character is:
     * - a letter,
     * - a digit, or
     * - an underscore.
     *
     * Extract the complete word from the source.
     *
     * Look up the word in the keywords map.
     *
     * If the word exists in the map, use its TokenType.
     *
     * Otherwise, use TokenType.IDENTIFIER.
     *
     * Finally, add the token to the token list.
     */

    int start = this.current -1;
    int count = 1;

    //Loop through group
    while (Character.isLetter(peek()) || peek() == '_'){
      char c = advance();
      count++;
    }

    String word = source.substring(start, this.current);

    //Create keyword token
    if (keywords.containsKey(word)){
      this.column = this.column - count;
      addToken(tokens, keywords.get(word), word);
      this.column = this.column + count;
      return;
    }


    if(peek() == '('){//Function token
      this.column = this.column - count;
      addToken(tokens, TokenType.FUNCTION, word);
      this.column = this.column + count;

    }else if(word.equals("return")){//Return token
      this.column = this.column - count;
      addToken(tokens, TokenType.RETURN, word);
      this.column = this.column + count-1;
      
    }else{//Identifier token
      this.column = this.column - count;
      addToken(tokens, TokenType.IDENTIFIER, word);
      this.column = this.column + count-1;
    }

  }

  /**
   * Checks whether the next character matches the expected character.
   *
   * This method is useful for recognizing two-character operators.
   * For example, after reading '=', this method can determine whether
   * another '=' follows.
   *
   * @param expected character expected at the current position
   * @return true if the next character matches expected; false otherwise
   */
  private boolean match(char expected) {

    /*
     * If there are no more characters, there is nothing to match.
     */
    if (isAtEnd()) {
      return false;
    }

    /*
     * If the next character is not the expected character,
     * leave the current position unchanged.
     */
    if (source.charAt(current) != expected) {
      return false;
    }

    /*
     * The expected character was found.
     * Consume it.
     */
    current++;
    column++;

    return true;
  }

  /**
   * Returns the current character and advances to the next position.
   *
   * @return the current character
   */
  private char advance() {

    /*
     * This method consumes exactly one character from the source.
     */
    char c = source.charAt(current);

    current++;
    column++;

    return c;
  }

  /**
   * Looks at the next character without consuming it.
   *
   * @return the next character, or '\0' if the end of the source
   *         has been reached
   */
  private char peek() {

    if (isAtEnd()) {
      return '\0';
    }

    return source.charAt(current);
  }

  /**
   * Determines whether the lexer has reached the end of the source.
   *
   * @return true if there are no more characters to scan
   */
  private boolean isAtEnd() {

    return current >= source.length();
  }

  /**
   * Creates a token and adds it to the token list.
   *
   * The token should contain the token type, lexeme, line number,
   * and column number corresponding to the lexical unit that was
   * recognized.
   *
   * @param tokens list to which the token should be added
   * @param type type of the token
   * @param text characters making up the token
   */
  private void addToken(List<Token> tokens, TokenType type, String text) {

    /*
     * TODO:
     *
     * Create a new Token object using:
     *
     * - type
     * - text
     * - line
     * - column
     *
     * Then add the new token to the tokens list.
     */
    Token newToken = new Token(type, text, this.line, this.column);
    tokens.add(newToken);

  }
}
