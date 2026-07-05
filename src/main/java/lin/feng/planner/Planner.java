package lin.feng.planner;

import lin.feng.planner.model.PlanResult;
import lin.feng.planner.model.PromptContext;
import lin.feng.tool.model.ToolResult;

public interface Planner {

  PlanResult plan(PromptContext context);
}