package lin.feng.tool;

import java.util.List;

/**
 * Registry of tools available to the agent runtime.
 *
 * <p>The registry is responsible for exposing the current tool set to the
 * planner and resolving tool calls by name during execution.
 */
public interface ToolRegistry {

  /**
   * Registers or replaces a tool under the name returned by {@link Tool#spec()}.
   *
   * @param tool tool implementation to make available
   */
  void register(Tool tool);

  /**
   * Resolves a registered tool by its public name.
   *
   * @param toolName name from a planner-generated tool call
   * @return matching tool implementation
   * @throws NullPointerException if the name is null or no tool is registered with that name
   */
  Tool get(String toolName);

  /**
   * Lists all tools currently available to the planner.
   *
   * @return snapshot-style list of registered tool implementations
   */
  List<Tool> list();
}
