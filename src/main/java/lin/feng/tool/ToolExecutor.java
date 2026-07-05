package lin.feng.tool;

import lin.feng.tool.model.ToolCall;
import lin.feng.tool.model.ToolResult;

public interface ToolExecutor {
  ToolResult execute(ToolCall toolCall);
}
