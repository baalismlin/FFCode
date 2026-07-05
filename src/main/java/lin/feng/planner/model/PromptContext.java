package lin.feng.planner.model;

import lin.feng.llm.model.Message;
import lin.feng.tool.model.ToolSpec;

import java.util.List;

public record PromptContext(
    String systemPrompt,
    List<Message> messages,
    List<ToolSpec> tools
) {
}
