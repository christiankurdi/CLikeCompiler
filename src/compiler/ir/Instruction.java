/** 
 *
 * @author Essa Imhmed
 * Not authored or modified by the student.
 */
package compiler.ir;

public class Instruction {

  private OpCode opcode;

  private String result;

  private String operand1;

  private String operand2;

  public Instruction(OpCode opcode, String result, String operand1, String operand2) {

    this.opcode = opcode;
    this.result = result;
    this.operand1 = operand1;
    this.operand2 = operand2;
  }

  public OpCode getOpcode() {

    return opcode;
  }

  public String getResult() {

    return result;
  }

  public String getOperand1() {

    return operand1;
  }

  public String getOperand2() {

    return operand2;
  }

  @Override
  public String toString() {

    switch (opcode) {
      case ASSIGN:
        return result + " = " + operand1;

      case ADD:
        return result + " = " + operand1 + " + " + operand2;

      case SUB:
        return result + " = " + operand1 + " - " + operand2;

      case MUL:
        return result + " = " + operand1 + " * " + operand2;

      case DIV:
        return result + " = " + operand1 + " / " + operand2;

      case PRINT:
        return "PRINT " + operand1;

      case LT:
        return result + " = " + operand1 + " < " + operand2;

      case GT:
        return result + " = " + operand1 + " > " + operand2;

      case EQ:
        return result + " = " + operand1 + " == " + operand2;

      case NE:
        return result + " = " + operand1 + " != " + operand2;

      case LABEL:
        return result + ":";

      case GOTO:
        return "GOTO " + result;

      case IF_FALSE:
        return "IF_FALSE " + operand1 + " GOTO " + result;

      default:
        return opcode.toString();
    }
  }
}
