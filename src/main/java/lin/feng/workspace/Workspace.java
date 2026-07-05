package lin.feng.workspace;

import java.nio.file.Path;
import java.util.List;

/**
 * File-system boundary available to tools.
 *
 * <p>Implementations should keep all operations constrained to {@link #root()}
 * so tools cannot accidentally read or write outside the active project.
 */
public interface Workspace {

  /**
   * Returns the root directory that bounds workspace operations.
   *
   * @return absolute or configured root path
   */
  Path root();

  /**
   * Reads a text file relative to the workspace root.
   *
   * @param path relative path inside the workspace
   * @return full file contents
   */
  String readFile(String path);

  /**
   * Writes text content to a file relative to the workspace root.
   *
   * @param path relative path inside the workspace
   * @param content text content to write
   */
  void writeFile(String path, String content);

  /**
   * Lists regular files under the workspace root.
   *
   * @return relative file paths
   */
  List<String> listFiles();

}
