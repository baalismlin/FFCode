package lin.feng.tool;

import lin.feng.tool.model.ToolContext;
import lin.feng.tool.model.ToolResult;
import lin.feng.tool.model.ToolSpec;
import tools.jackson.databind.JsonNode;

/**
 * Executable capability exposed to the agent.
 *
 * <p>A tool describes itself through {@link #spec()} so the planner can decide
 * when to call it, and performs work through {@link #execute(JsonNode,
 * ToolContext)} using JSON arguments produced by the planner.
 */
public interface Tool {

  /**
   * Returns the stable public description of this tool.
   *
   * @return the name and human-readable description used in planner prompts
   */
  ToolSpec spec();

  /**
   * Executes the tool with planner-provided arguments.
   *
   * @param args JSON object containing arguments accepted by this tool
   * @param toolContext runtime services available to tools, such as workspace access
   * @return execution result, including success state, user-visible content, and duration
   */
  ToolResult execute(JsonNode args, ToolContext toolContext);
}
