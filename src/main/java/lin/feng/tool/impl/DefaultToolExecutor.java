package lin.feng.tool.impl;

import lin.feng.tool.ToolExecutor;
import lin.feng.tool.ToolRegistry;
import lin.feng.tool.model.ToolCall;
import lin.feng.tool.model.ToolContext;
import lin.feng.tool.model.ToolResult;
import lin.feng.workspace.Workspace;

import java.util.Objects;

public class DefaultToolExecutor implements ToolExecutor {
  private final ToolRegistry registry;
  private final Workspace workspace;

  public DefaultToolExecutor(ToolRegistry registry, Workspace workspace) {
    this.registry = registry;
    this.workspace = workspace;
  }

  @Override
  public ToolResult execute(ToolCall toolCall) {
    ToolContext toolContext = new ToolContext(workspace);
    return registry
        .get(toolCall.toolName())
        .execute(toolCall.arguments(), toolContext);
  }
}
