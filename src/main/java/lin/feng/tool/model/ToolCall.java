package lin.feng.tool.model;

import tools.jackson.databind.JsonNode;

public record ToolCall(
    String toolName,
    JsonNode arguments
) {
}
