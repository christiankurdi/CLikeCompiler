/**
 *
 * @author Essa Imhmed
 * Not authored or modified by the student.
 */
package compiler.ir;

import java.util.ArrayList;
import java.util.List;

public class IRProgram {

  private List<Instruction> instructions;

  public IRProgram() {

    instructions = new ArrayList<>();
  }

  public void add(Instruction instruction) {

    instructions.add(instruction);
  }

  public List<Instruction> getInstructions() {

    return instructions;
  }

  public void print() {

    for (Instruction instruction : instructions) {

      System.out.println(instruction);
    }
  }
}
