package lin.feng.tool.model;

import java.time.Duration;

public record ToolResult(
    boolean success,
    String content,
    Duration duration
) {
}
