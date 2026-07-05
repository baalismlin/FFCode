package lin.feng.runtime;

/**
 * Coordinates the agent loop for a single user task.
 *
 * <p>An implementation typically records the task in memory, builds prompt
 * context, asks the planner for the next step, executes requested tools, and
 * repeats until the planner marks the task as finished.
 */
public interface AgentRuntime {

  /**
   * Runs the agent until the task is completed or progress can no longer be made.
   *
   * @param task natural-language user request to handle
   */
  void run(String task);
}
