/**
 * Defines an indvidual token. 
 *
 * @author Essa Imhmed
 * Not authored or modified by the student.
 */
package compiler.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FileUtil {

  public static String readFile(String path) {

    try {

      return new String(Files.readAllBytes(Paths.get(path)));

    } catch (IOException e) {
      throw new RuntimeException("Cannot read file: " + path);
    }
  }
}
