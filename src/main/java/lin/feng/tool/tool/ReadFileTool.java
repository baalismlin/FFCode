package lin.feng.tool.tool;

import lin.feng.tool.Tool;
import lin.feng.tool.model.ToolContext;
import lin.feng.tool.model.ToolResult;
import lin.feng.tool.model.ToolSpec;
import tools.jackson.databind.JsonNode;

import java.time.Duration;

public class ReadFileTool implements Tool {
  @Override
  public ToolSpec spec() {
    return new ToolSpec("read_file", "");
  }

  @Override
  public ToolResult execute(JsonNode args, ToolContext toolContext) {
    String path = args.get("path").asString();
    long from = System.nanoTime();
    try {
      String content =
          toolContext.workspace().readFile(path);

      String truncated = truncate(content, 8000);

      Duration duration = Duration.ofNanos(System.nanoTime() - from);
      return new ToolResult(
          true,
          truncated,
          duration
      );

    } catch (Exception e) {
      Duration duration = Duration.ofNanos(System.nanoTime() - from);
      return new ToolResult(
          false,
          "Error reading file: " + e.getMessage(),
          duration
      );
    }
  }

  private String truncate(String content, int maxChars) {
    if (content.length() <= maxChars) {
      return content;
    }
    return content.substring(0, maxChars)
        + "\n... (truncated)";
  }
}
