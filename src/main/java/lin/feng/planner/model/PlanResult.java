package lin.feng.planner.model;

import lin.feng.tool.model.ToolCall;

import java.util.List;

public record PlanResult(
    String thought,

    List<ToolCall> toolCalls,

    boolean finished
) {

}
