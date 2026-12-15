/**
 *
 * @author Essa Imhmed & Christian Kurdi
 */
package compiler.ir;

import compiler.ast.*;

public class IRGenerator {

  private IRProgram program;
  private int tempCount;
  private int labelCount;

  /**
   * Constructor: Initializes the IR program and counters
   * used to generate unique temporary variables and labels.
   */
  public IRGenerator() {

    this.program = new IRProgram();
    this.tempCount = 0;
    this.labelCount = 0;
  }

  /**
   * Generates the intermediate representation of a program.
   *
   * This method processes each statement in the AST by calling
   * generateStatement(). The generated instructions are added
   * to the IRProgram.
   *
   * @param node The root node of the AST.
   * @return The generated IR program.
   */
  public IRProgram generate(ProgramNode node) {

    for (Statement statement : node.getStatements()) {

      generateStatement(statement);
    }

    return program;
  }

  /**
   * Generates IR instructions for a statement.
   *
   * This method identifies the type of statement and generates
   * the corresponding IR instructions.
   *
   * The AssignmentStatement implementation is provided as an
   * example. Complete the remaining statement types.
   *
   * Requirements:
   *
   * 1. IfStatement:
   *    - Generate instructions for the condition.
   *    - Create a new label representing the end of the if statement.
   *    - Generate an IF_FALSE instruction that jumps to this label
   *      when the condition evaluates to false.
   *    - Generate instructions for every statement in the body.
   *    - Add a LABEL instruction marking the end of the if statement.
   *
   * 2. WhileStatement:
   *    - Create two labels: one for the beginning of the loop
   *      and another for its end.
   *    - Add a LABEL instruction marking the beginning of the loop.
   *    - Generate instructions for the loop condition.
   *    - Add an IF_FALSE instruction that jumps to the end label
   *      when the condition evaluates to false.
   *    - Generate instructions for every statement in the loop body.
   *    - Add a GOTO instruction to jump back to the beginning
   *      of the loop.
   *    - Add a LABEL instruction marking the end of the loop.
   *
   * 3. PrintStatement:
   *    - Generate instructions for the expression being printed.
   *    - Add a PRINT instruction using the resulting value.
   *
   * Important:
   * Use generateExpression() to generate the instructions
   * for expressions and generateStatement() to process
   * statements inside the body of control-flow statements.
   *
   * @param statement The statement to translate into IR.
   */
  private void generateStatement(Statement statement) {

    if (statement instanceof AssignmentStatement) {

      // PROVIDED EXAMPLE: AssignmentStatement

      AssignmentStatement assign = (AssignmentStatement) statement;

      String value = generateExpression(assign.getExpression());

      program.add(
          new Instruction(
              OpCode.ASSIGN,
              assign.getVariable(),
              value,
              null));

    } else if (statement instanceof IfStatement) {

      IfStatement if_Statement = (IfStatement) statement;

      String condition = generateExpression(if_Statement.getCondition());//Make instructions for condition

      //Handle optional else statement
      if(if_Statement.getElseBody() != null){
        String else_stmt = newLabel();
        String end_of = newLabel();

        program.add(//Make instructions for the if_false code
          new Instruction(
            OpCode.IF_FALSE,
            else_stmt,
            condition,
            null));

        //If body    
        for(Statement line : if_Statement.getBody()){//Make instructions for each statement within if statement
          generateStatement(line);
        }

        //Bypass else statement
        program.add(
        new Instruction(
          OpCode.GOTO,
          end_of,
          null,
          null
        ));

        program.add(//Make instructions for start of else
        new Instruction(
          OpCode.LABEL,
          else_stmt,
          null,
          null));

        for(Statement line : if_Statement.getElseBody()){
          generateStatement(line);
        }

        program.add(//Make instructions for end
          new Instruction(
            OpCode.LABEL,
            end_of,
            null,
            null));

      } else {
      
        String end_of = newLabel();

        program.add(//Make instructions for the if_false code
          new Instruction(
            OpCode.IF_FALSE,
            end_of,
            condition,
            null));

        for(Statement line : if_Statement.getBody()){//Make instructions for each statement within if statement
          generateStatement(line);
        }

        program.add(//Make instructions for if condition being false with no else
          new Instruction(
            OpCode.LABEL,
            end_of,
            null,
            null));
      }

    } else if (statement instanceof WhileStatement) {

      WhileStatement while_statement = (WhileStatement) statement;

      String start_of = newLabel();
      String end_of = newLabel();


      program.add(//Make instructions for start of loop
        new Instruction(
          OpCode.LABEL,
          start_of,
          null,
          null));

      String condition = generateExpression(while_statement.getCondition());//Make instructions for condition


      program.add(//Make instructions for code to break out of loop
        new Instruction(
          OpCode.IF_FALSE,
          end_of,
          condition,
          null));


      for(Statement line : while_statement.getBody()){//Make instructions for each statement within while body
        generateStatement(line);
      }

      program.add(//Make instructions for the goto to loop back
        new Instruction(
          OpCode.GOTO,
          start_of,
          null,
          null
        ));


      program.add(//Make instructions for condition being false to break from the loop
        new Instruction(
          OpCode.LABEL,
          end_of,
          null,
          null));

    } else if (statement instanceof PrintStatement) {

      PrintStatement print = (PrintStatement) statement;

      String condition = generateExpression(print.getExpression());

      program.add(
        new Instruction(
          OpCode.PRINT,
          null,
          condition,
          null));

    }
  }

  /**
   * Generates IR instructions for an expression and returns
   * a string representing the result of that expression.
   *
   * The method handles three types of expressions:
   *
   * 1. NumberExpression:
   *    This implementation is provided as an example.
   *    Return the numeric value as a String.
   *
   * 2. VariableExpression:
   *    - Retrieve the variable name.
   *    - Return the variable name as a String.
   *    - No IR instruction is needed for a variable expression.
   *
   * 3. BinaryExpression:
   *    - Retrieve the left and right operands.
   *    - Recursively call generateExpression() on both operands.
   *    - Determine the opcode corresponding to the operator.
   *    - Generate a new temporary variable using newTemp().
   *    - Create an Instruction using the opcode, temporary
   *      variable, and the two operands.
   *    - Add the instruction to the IR program.
   *    - Return the temporary variable name.
   *
   * Important:
   * A recursive call to generateExpression() may generate
   * additional instructions before returning its result.
   * This is necessary for nested binary expressions.
   *
   * For example, the expression (a + 5) * b requires
   * generating the addition instruction before the
   * multiplication instruction.
   *
   * @param expression The expression to translate into IR.
   * @return A String representing the expression's value.
   */
  private String generateExpression(Expression expression) {

    if (expression instanceof NumberExpression) {

      // PROVIDED EXAMPLE: NumberExpression

      NumberExpression number = (NumberExpression) expression;

      return Integer.toString(number.getValue());
    }

    if (expression instanceof BooleanExpression){

      BooleanExpression bool = (BooleanExpression) expression;

      return Boolean.toString(bool.getValue());
    }

    if (expression instanceof VariableExpression) {

      VariableExpression variable = (VariableExpression) expression;

      return variable.getName();

    }

    if (expression instanceof BinaryExpression) {

      BinaryExpression binary_Express = (BinaryExpression) expression;

      String left = generateExpression(binary_Express.getLeft());
      String right = generateExpression(binary_Express.getRight());
      String operator = binary_Express.getOperator();

      //Need to create OpCode enum based on operator
      OpCode this_Opcode = null;
      switch(operator){
        case "+":
          this_Opcode = OpCode.ADD;
          break;

        case "-":
          this_Opcode = OpCode.SUB;
          break;

        case "*":
          this_Opcode = OpCode.MUL;
          break;

        case "/":
          this_Opcode = OpCode.DIV;
          break;

        case ">":
          this_Opcode = OpCode.GT;
          break;

        case "<":
          this_Opcode = OpCode.LT;
          break;

        case "==":
          this_Opcode = OpCode.EQ;
          break;

        case "!=":
          this_Opcode = OpCode.NE;
          break;
      }

      String tempVariable = newTemp();

      if(this_Opcode != null){
        program.add(
          new Instruction(
            this_Opcode, 
            tempVariable, 
            left, 
            right));

          return tempVariable;
      }


    }

    throw new RuntimeException("Unsupported expression");
  }

  /**
   * Generates a unique temporary variable name.
   *
   * Temporary variables are used to store the intermediate
   * results of binary expressions.
   *
   * Examples: t1, t2, t3, ...
   *
   * @return A unique temporary variable name.
   */
  private String newTemp() {

    tempCount++;

    return "t" + tempCount;
  }

  /**
   * Generates a unique label name.
   *
   * Labels are used as targets for conditional and
   * unconditional jump instructions.
   *
   * Examples: L1, L2, L3, ...
   *
   * @return A unique label name.
   */
  private String newLabel() {

    labelCount++;

    return "L" + labelCount;
  }
}
