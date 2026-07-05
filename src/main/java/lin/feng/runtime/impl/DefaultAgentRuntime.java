package lin.feng.runtime;

import lin.feng.memory.Memory;
import lin.feng.planner.ContextBuilder;
import lin.feng.planner.PlanResult;
import lin.feng.planner.Planner;
import lin.feng.planner.PromptContext;
import lin.feng.tool.ToolExecutor;
import lin.feng.tool.ToolResult;
import lin.feng.workspace.Workspace;

public class DefaultAgentRuntime implements AgentRuntime {

  private Planner planner;

  private ToolExecutor toolExecutor;

  private Workspace workspace;

  private ContextBuilder contextBuilder;

  private Memory memory;

  @Override
  public void run(String task) {


    while(true){

      PromptContext promptContext = contextBuilder.build(memory);

      PlanResult planResult = planner.plan(promptContext);

      if(planResult.finished()){
        break;
      }

      for(var toolCall : planResult.toolCalls()){

        ToolResult result =
            toolExecutor.execute(toolCall);

        planner.observe(result);
      }
    }

  }
}