package lin.feng.tool;

import lin.feng.tool.model.ToolContext;
import lin.feng.tool.model.ToolResult;
import lin.feng.tool.model.ToolSpec;
import tools.jackson.databind.JsonNode;

public interface Tool {
  ToolSpec spec();

  ToolResult execute(JsonNode args, ToolContext toolContext);
}
