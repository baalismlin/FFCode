package lin.feng.planner;

import lin.feng.memory.Memory;
import lin.feng.planner.model.PromptContext;

/**
 * Builds planner-ready prompt context from runtime state.
 */
public interface ContextBuilder {

  /**
   * Converts current memory into chat messages and attaches system instructions
   * plus available tool specifications.
   *
   * @param memory conversation and execution history to include
   * @return complete context passed to the planner
   */
  PromptContext build(Memory memory);
}
