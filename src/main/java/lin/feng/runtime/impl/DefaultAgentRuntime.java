package lin.feng.runtime.impl;

import lin.feng.memory.Memory;
import lin.feng.memory.model.ToolCallEntry;
import lin.feng.memory.model.ToolResultEntry;
import lin.feng.memory.model.UserMessageEntry;
import lin.feng.planner.ContextBuilder;
import lin.feng.planner.model.PlanResult;
import lin.feng.planner.Planner;
import lin.feng.planner.model.PromptContext;
import lin.feng.runtime.AgentRuntime;
import lin.feng.tool.ToolExecutor;
import lin.feng.tool.model.ToolResult;
import lin.feng.workspace.Workspace;

import java.time.Instant;

public class DefaultAgentRuntime implements AgentRuntime {

  private Planner planner;

  private ToolExecutor toolExecutor;

  private Workspace workspace;

  private ContextBuilder contextBuilder;

  private Memory memory;

  @Override
  public void run(String task) {

    memory.append(new UserMessageEntry(Instant.now(), task));

    while(true){

      PromptContext promptContext = contextBuilder.build(memory);

      PlanResult planResult = planner.plan(promptContext);

      if(planResult.finished()){
        break;
      }

      for(var toolCall : planResult.toolCalls()){
        memory.append(new ToolCallEntry(Instant.now(), toolCall.toolName(), toolCall.arguments()));

        ToolResult toolResult =
            toolExecutor.execute(toolCall);

        memory.append(new ToolResultEntry(Instant.now(), toolCall.toolName(), toolResult.success(), toolResult.content(), toolResult.duration()));
      }
    }

  }
}