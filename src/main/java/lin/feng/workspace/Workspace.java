package lin.feng.workspace;

import java.nio.file.Path;
import java.util.List;

public interface Workspace {

  Path root();

  String readFile(String path);

  void writeFile(String path, String content);

  List<String> listFiles();

}