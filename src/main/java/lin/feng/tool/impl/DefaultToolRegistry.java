package lin.feng.tool.impl;

import lin.feng.tool.Tool;
import lin.feng.tool.ToolRegistry;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public class DefaultToolRegistry implements ToolRegistry {
  private final Map<String, Tool> tools;

  public DefaultToolRegistry(Map<String, Tool> tools) {
    this.tools = tools;
  }

  @Override
  public void register(Tool tool) {
    Objects.requireNonNull(tool);
    tools.put(tool.spec().name(), tool);
  }

  @Override
  public Tool get(String toolName) {
    Tool tool = tools.get(Objects.requireNonNull(toolName));
    return Objects.requireNonNull(tool);
  }

  @Override
  public List<Tool> list() {
    return tools.values().stream().toList();
  }
}
