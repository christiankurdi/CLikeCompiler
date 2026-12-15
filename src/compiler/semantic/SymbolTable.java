/**
 *
 * @author Essa Imhmed
 * Not authored or modified by the student.
 */
package compiler.semantic;

import java.util.HashMap;
import java.util.Map;

public class SymbolTable {

  private Map<String, Symbol> symbols;

  public SymbolTable() {

    symbols = new HashMap<>();
  }

  public void define(Symbol symbol) {

    if (symbols.containsKey(symbol.getName())) {

      throw new RuntimeException("Variable already declared: " + symbol.getName());
    }

    symbols.put(symbol.getName(), symbol);
  }

  public Symbol lookup(String name) {

    return symbols.get(name);
  }
}
