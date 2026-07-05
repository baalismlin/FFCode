package lin.feng.tool;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public class DefaultToolRegistry implements ToolRegistry {
  private Map<String, Tool> tools;

  @Override
  public void register(Tool tool) {
    Objects.requireNonNull(tool);
    tools.put(tool.spec().name(), tool);
  }

  @Override
  public Tool get(String toolName) {
    Objects.requireNonNull(toolName);
    Tool tool = tools.get(toolName);
    Objects.requireNonNull(tool);
    return tool;
  }

  @Override
  public List<Tool> list() {
    return tools.values().stream().toList();
  }
}
