package lin.feng.planner;

import lin.feng.tool.ToolCall;

import java.util.List;

public record PlanResult(
    String assistantMessage,

    List<ToolCall> toolCalls,

    boolean finished
) {

}
