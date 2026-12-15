/**
 *
 * @author Essa Imhmed & Christian Kurdi
 */
package compiler.codegen;

import compiler.ir.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class JVMCodeGenerator {

  private StringBuilder code;

  private Map<String, Integer> locals;

  private int nextLocal;

  public JVMCodeGenerator() {

    code = new StringBuilder();

    locals = new HashMap<>();

    // JVM local 0 is args[]
    nextLocal = 1;
  }

  public void generate(IRProgram program) throws IOException {

    emitHeader();

    for (Instruction instruction : program.getInstructions()) {

      generateInstruction(instruction);
    }

    emitFooter();
    System.out.println("----------Main.j file---------------");
    System.out.println(code.toString());

    FileWriter writer = new FileWriter("Main.j");

    writer.write(code.toString());

    writer.close();
  }

  private void emitHeader() {

    code.append(".class public Main\n");

    code.append(".super java/lang/Object\n\n");

    code.append(".method public static main([Ljava/lang/String;)V\n");

    code.append(".limit stack 100\n");

    code.append(".limit locals 100\n\n");
  }

  private void emitFooter() {

    code.append("return\n");

    code.append(".end method\n");
  }

  private void generateInstruction(Instruction instruction) {

    switch (instruction.getOpcode()) {
      case ASSIGN:
        generateAssignment(instruction);

        break;

      case ADD:
        generateBinary("iadd", instruction);

        break;

      case SUB:
        generateBinary("isub", instruction);

        break;

      case MUL:
        generateBinary("imul", instruction);

        break;

      case DIV:
        generateBinary("idiv", instruction);

        break;

      case LT:
        generateLessThan(instruction);

        break;

      case GT:
        generateGreaterThan(instruction);
      
      case EQ:
        generateEquals(instruction);

        break;

      case NE:
        generateNotEquals(instruction);

        break;

      case IF_FALSE:
        generateIfFalse(instruction);

        break;

      case GOTO:
        code.append("goto " + instruction.getResult() + "\n");

        break;

      case LABEL:
        code.append(instruction.getResult() + ":\n");

        break;

      case PRINT:
        generatePrint(instruction);

        break;

      default:
        System.out.println("Unsupported opcode: " + instruction.getOpcode());
    }
  }

  private void generateAssignment(Instruction instruction) {

    String value = instruction.getOperand1();

    if (value.matches("\\d+")) {

      code.append("ldc " + value + "\n");

    } else if (value.equals("true")){

      code.append("iconst_1\n");

    } else if (value.equals("false")){

      code.append("iconst_0\n");

    } else {

      code.append("iload " + getLocalIndex(value) + "\n");
    }

    code.append("istore " + getLocalIndex(instruction.getResult()) + "\n\n");
  }

  private void generateBinary(String operation, Instruction instruction) {

    if (instruction.getOperand1().matches("\\d+")) {

      code.append("ldc " + instruction.getOperand1() + "\n");

    } else {

      code.append("iload " + getLocalIndex(instruction.getOperand1()) + "\n");
    }

    if (instruction.getOperand2().matches("\\d+")) {

      code.append("ldc " + instruction.getOperand2() + "\n");

    } else {

      code.append("iload " + getLocalIndex(instruction.getOperand2()) + "\n");
    }

    code.append(operation + "\n");

    code.append("istore " + getLocalIndex(instruction.getResult()) + "\n\n");
  }

  private void generateLessThan(Instruction instruction) {

    String result = instruction.getResult();

    if (instruction.getOperand1().matches("\\d+")) {//Need to load operand 1 as variable or constant accordingly

      code.append("ldc " + instruction.getOperand1() + "\n");

    } else {

      code.append("iload " + getLocalIndex(instruction.getOperand1()) + "\n");
    }

    if (instruction.getOperand2().matches("\\d+")) {//Need to load operand 2 as variable or constant accordingly

      code.append("ldc " + instruction.getOperand2() + "\n");

    } else {

      code.append("iload " + getLocalIndex(instruction.getOperand2()) + "\n");
    }

    code.append("if_icmplt TRUE_" + result + "\n");//compares the operands 1 < 2

    code.append("iconst_0\n");//This is for failing the less than comparison, value 0 pushed to stack

    code.append("goto END_" + result + "\n");

    code.append("TRUE_" + result + ":\n");//Label for true comparison

    code.append("iconst_1\n");//This is for passing comparison, value 1 pushed to stack

    code.append("END_" + result + ":\n");//End of branching

    code.append("istore " + getLocalIndex(result) + "\n\n");//Store result in variable
  }

  private void generateGreaterThan(Instruction instruction){
    
    String result = instruction.getResult();

    if (instruction.getOperand1().matches("\\d+")) {//Need to load operand 1 as variable or constant accordingly

      code.append("ldc " + instruction.getOperand1() + "\n");

    } else {

      code.append("iload " + getLocalIndex(instruction.getOperand1()) + "\n");
    }

    if (instruction.getOperand2().matches("\\d+")) {//Need to load operand 2 as variable or constant accordingly

      code.append("ldc " + instruction.getOperand2() + "\n");

    } else {

      code.append("iload " + getLocalIndex(instruction.getOperand2()) + "\n");
    }

    code.append("if_icmpgt TRUE_" + result + "\n");//compares the operands 1 < 2

    code.append("iconst_0\n");//This is for failing the greater than comparison, value 0 pushed to stack

    code.append("goto END_" + result + "\n");

    code.append("TRUE_" + result + ":\n");//Label for true comparison

    code.append("iconst_1\n");//This is for passing comparison, value 1 pushed to stack

    code.append("END_" + result + ":\n");//End of branching

    code.append("istore " + getLocalIndex(result) + "\n\n");//Store result in variable
  }
  
  private void generateEquals(Instruction instruction){

    String result = instruction.getResult();

    if (instruction.getOperand1().matches("\\d+")) {//Need to load operand 1 as variable or constant accordingly

      code.append("ldc " + instruction.getOperand1() + "\n");

    } else {

      code.append("iload " + getLocalIndex(instruction.getOperand1()) + "\n");
    }

    if (instruction.getOperand2().matches("\\d+")) {//Need to load operand 2 as variable or constant accordingly

      code.append("ldc " + instruction.getOperand2() + "\n");

    } else {

      code.append("iload " + getLocalIndex(instruction.getOperand2()) + "\n");
    }

    code.append("if_icmpeq TRUE_" + result + "\n");//compares the operands 1 == 2

    code.append("iconst_0\n");//This is for failing the equal comparison, value 0 pushed to stack

    code.append("goto END_" + result + "\n");

    code.append("TRUE_" + result + ":\n");//Label for true comparison

    code.append("iconst_1\n");//This is for passing comparison, value 1 pushed to stack

    code.append("END_" + result + ":\n");//End of branching

    code.append("istore " + getLocalIndex(result) + "\n\n");//Store result in variable


  }

  private void generateNotEquals(Instruction instruction){

    String result = instruction.getResult();

    if (instruction.getOperand1().matches("\\d+")) {//Need to load operand 1 as variable or constant accordingly

      code.append("ldc " + instruction.getOperand1() + "\n");

    } else {

      code.append("iload " + getLocalIndex(instruction.getOperand1()) + "\n");
    }

    if (instruction.getOperand2().matches("\\d+")) {//Need to load operand 2 as variable or constant accordingly

      code.append("ldc " + instruction.getOperand2() + "\n");

    } else {

      code.append("iload " + getLocalIndex(instruction.getOperand2()) + "\n");
    }

    code.append("if_icmpne TRUE_" + result + "\n");//compares the operands 1 != 2

    code.append("iconst_0\n");//This is for failing the not equal comparison, value 0 pushed to stack

    code.append("goto END_" + result + "\n");

    code.append("TRUE_" + result + ":\n");//Label for true comparison

    code.append("iconst_1\n");//This is for passing comparison, value 1 pushed to stack

    code.append("END_" + result + ":\n");//End of comparison

    code.append("istore " + getLocalIndex(result) + "\n\n");//Store result in variable

  }

  private void generateIfFalse(Instruction instruction) {

    String condition = instruction.getOperand1();

    String label = instruction.getResult();
    
    if (condition.equals("true")) {

      code.append("iconst_1\n");

    } else if (condition.equals("false")){

      code.append("iconst_0\n");

    } else {

      code.append("iload " + getLocalIndex(condition) + "\n");
    }

    code.append("ifeq " + label + "\n\n");
  }

  private void generatePrint(Instruction instruction) {

    code.append("getstatic java/lang/System/out Ljava/io/PrintStream;\n");


    if (instruction.getOperand1().matches("\\d+")) {//Need to load operand 1 as variable or constant accordingly

      code.append("ldc " + instruction.getOperand1() + "\n");

    } else {

      code.append("iload " + getLocalIndex(instruction.getOperand1()) + "\n");
    }

    code.append("invokevirtual java/io/PrintStream/println(I)V\n\n");
  }

  private int getLocalIndex(String variable) {

    if (!locals.containsKey(variable)) {

      locals.put(variable, nextLocal);

      nextLocal++;
    }

    return locals.get(variable);
  }
}
