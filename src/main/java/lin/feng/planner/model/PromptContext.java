package lin.feng.planner;

import lin.feng.llm.Message;
import lin.feng.tool.ToolSpec;

import java.util.List;

public record PromptContext(
    String systemPrompt,
    List<Message> messages,
    List<ToolSpec> tools
) {
}
