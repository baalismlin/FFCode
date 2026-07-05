package lin.feng.tool;

import lin.feng.tool.model.ToolCall;
import lin.feng.tool.model.ToolResult;

public class DefaultToolExecutor implements ToolExecutor {
  private final ToolRegistry registry;

  public DefaultToolExecutor(ToolRegistry registry) {
    this.registry = registry;
  }

  @Override
  public ToolResult execute(ToolCall toolCall) {
    return registry
        .get(toolCall.toolName())
        .execute(toolCall.arguments());
  }
}
