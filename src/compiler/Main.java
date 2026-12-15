/**
 *
 * @author Christian Kurdi
 */
package compiler;

import compiler.ast.*;
import compiler.lexer.*;
import compiler.parser.*;
import compiler.semantic.*;
import compiler.ir.*;
import compiler.codegen.*;
import compiler.util.FileUtil;
import java.util.List;
import java.io.IOException;

public class Main {

  public static void main(String[] args) {

    if (args.length == 0) {

      System.out.println("Usage: ant run -Dargs=<file>");

      return;
    }

    System.out.println("Tiny C-Like Compiler Starting...");

    String fileName = args[0];

    String source = FileUtil.readFile(fileName);

    System.out.println("Source:");
    System.out.println("------------------");
    System.out.println(source);

    Lexer lexer = new Lexer(source);

    List<Token> tokens = lexer.scanTokens();

    System.out.println();
    System.out.println("Tokens:");
    System.out.println("----------------");

    for (Token token : tokens) {

      System.out.println(token);
    }
    
    System.out.println();
    System.out.println("Abstract Syntax Tree:");
    System.out.println("----------------");

    Parser parser = new Parser(tokens);

    ProgramNode program = null;
    try{//Needed for exception handling output to correctly be placed for parser, not within tokens output from lexer
      program = parser.parse();
      program.print("");
    }catch (RuntimeException e){
      System.out.println("Parsing Error: " + e.getMessage());
      System.exit(1);
    }

    if(program != null){
      try{
        SemanticAnalyzer analyzer = new SemanticAnalyzer();
        analyzer.analyze(program);

        //Create Intermediate Code
        IRGenerator irGenerator = new IRGenerator();
        IRProgram irProgram = irGenerator.generate(program);
        irProgram.print();

        try{
          JVMCodeGenerator jvmGenerator = new JVMCodeGenerator();
          jvmGenerator.generate(irProgram);
        }catch (IOException e){
          e.printStackTrace();
          System.exit(1);
        }

      }catch (RuntimeException e){
        System.out.println(e.getMessage());
        System.exit(1);
      }


    }
  }
}
  