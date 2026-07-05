package lin.feng.planner.impl;

import lin.feng.llm.LLMClient;
import lin.feng.llm.model.LLMResponse;
import lin.feng.llm.model.Message;
import lin.feng.llm.model.Role;
import lin.feng.planner.Planner;
import lin.feng.planner.model.PlanResult;
import lin.feng.planner.model.PromptContext;
import lin.feng.tool.model.ToolSpec;
import lin.feng.util.JsonUtil;

import java.util.ArrayList;
import java.util.List;

public class DefaultPlanner implements Planner {
  private final LLMClient llmClient;

  public DefaultPlanner(LLMClient llmClient) {
    this.llmClient = llmClient;
  }

  @Override
  public PlanResult plan(PromptContext context) {
    List<Message> messages = new ArrayList<>();
    messages.add(new Message(Role.SYSTEM, context.systemPrompt()));

    for (ToolSpec tool : context.tools()) {
      messages.add(new Message(Role.TOOL, JsonUtil.toJson(tool)));
    }

    messages.addAll(context.messages());

    LLMResponse llmResponse = llmClient.chat(messages);

    PlanResult planResult = JsonUtil.fromJson(llmResponse.content(), PlanResult.class);
    return planResult;
  }
}
