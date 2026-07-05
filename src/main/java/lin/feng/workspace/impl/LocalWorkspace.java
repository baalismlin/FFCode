package lin.feng.workspace.impl;

import lin.feng.workspace.Workspace;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class LocalWorkspace implements Workspace {

  private final Path root;

  public LocalWorkspace(Path root) {
    this.root = root;
  }

  @Override
  public String readFile(String path) {
    try {
      Path filePath = root.resolve(path).normalize();

      if (!filePath.startsWith(root)) {
        throw new SecurityException("Path traversal detected");
      }

      return Files.readString(filePath);
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  @Override
  public List<String> listFiles() {
    try (Stream<Path> stream = Files.walk(root)) {
      return stream
          .filter(Files::isRegularFile)
          .map(root::relativize)
          .map(Path::toString)
          .toList();
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  @Override
  public void writeFile(String path, String content) {
    try {
      Path filePath = root.resolve(path).normalize();

      if (!filePath.startsWith(root)) {
        throw new SecurityException("Path traversal detected");
      }

      Files.createDirectories(filePath.getParent());
      Files.writeString(filePath, content);

    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  @Override
  public Path root() {
    return root;
  }
}