package lin.feng.planner;

import lin.feng.planner.model.PlanResult;
import lin.feng.planner.model.PromptContext;

/**
 * Decides the agent's next action from the current prompt context.
 */
public interface Planner {

  /**
   * Produces either tool calls to execute next or a finished result.
   *
   * @param context prompt context containing system instructions, memory-derived messages, and tools
   * @return planner decision for the next runtime iteration
   */
  PlanResult plan(PromptContext context);
}
