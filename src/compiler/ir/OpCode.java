/**
 *
 * @author Essa Imhmed
 * Not authored or modified by the student.
 */
package compiler.ir;

public enum OpCode {
  ASSIGN,

  ADD,
  SUB,
  MUL,
  DIV,

  GT,//Greater than
  LT,//Less than
  EQ,//Equals
  NE,//Not equal

  LABEL,

  GOTO,

  IF_FALSE,

  PRINT
}
