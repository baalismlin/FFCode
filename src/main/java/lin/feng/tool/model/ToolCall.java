package lin.feng.tool;

import tools.jackson.databind.JsonNode;

public record ToolCall(
    String toolName,
    JsonNode arguments
) {
}
