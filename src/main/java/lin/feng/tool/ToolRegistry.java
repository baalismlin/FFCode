package lin.feng.tool;

import java.util.List;

public interface ToolRegistry {

  void register(Tool tool);

  Tool get(String toolName);

  List<Tool> list();
}