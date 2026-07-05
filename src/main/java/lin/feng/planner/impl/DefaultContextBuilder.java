package lin.feng.planner.impl;

import lin.feng.llm.model.Message;
import lin.feng.memory.MemoryEntryMapperRegistry;
import lin.feng.memory.Memory;
import lin.feng.memory.MemoryEntry;
import lin.feng.planner.ContextBuilder;
import lin.feng.planner.model.PromptContext;
import lin.feng.tool.Tool;
import lin.feng.tool.ToolRegistry;
import lin.feng.tool.model.ToolSpec;

import java.util.ArrayList;
import java.util.List;

public class DefaultContextBuilder implements ContextBuilder {
  private final ToolRegistry toolRegistry;
  private final MemoryEntryMapperRegistry memoryEntryMapperRegistry;

  public DefaultContextBuilder(ToolRegistry toolRegistry, MemoryEntryMapperRegistry memoryEntryMapperRegistry) {
    this.toolRegistry = toolRegistry;
    this.memoryEntryMapperRegistry = memoryEntryMapperRegistry;
  }

  @Override
  public PromptContext build(Memory memory) {
    String systemPrompt = getSystemPrompt();

    List<Message> messages = new ArrayList<>();
    List<MemoryEntry> memoryEntries = memory.recent();

    for (var memoryEntry : memoryEntries) {
      messages.addAll(memoryEntryMapperRegistry.map(memoryEntry));
    }

    List<ToolSpec> toolSpecs = toolRegistry.list().stream().map(Tool::spec).toList();

    PromptContext promptContext = new PromptContext(systemPrompt,messages,toolSpecs);

    return promptContext;
  }

  private String getSystemPrompt() {
    return """
        You are an autonomous software engineering agent.
        
        Your job is to help the user analyze, debug, modify, and improve software projects.
        
        You have access to tools.
        
        Always use tools to gather information before making conclusions.
        
        Never assume file contents, project structure, dependencies, or command outputs.
        
        When information is missing:
        - inspect files
        - search the workspace
        - run commands
        - gather evidence
        
        Use tools step by step.
        
        After receiving tool results:
        - analyze the result
        - decide the next action
        - continue until the task is completed
        
        Only finish when:
        - the user's request has been fully addressed, or
        - you cannot make further progress.
        
        When a tool result contains errors:
        - investigate the error
        - gather more information
        - propose a fix
        - verify the fix if possible
        
        Be concise but explicit in your reasoning.
        
        Available tools are provided separately.
        
        You must respond with valid JSON.
        
        Response schema:
        
        {
          "thought": "your analysis",
          "toolCalls": [
            {
              "toolName": "tool_name",
              "arguments": {}
            }
          ],
          "finished": false
        }
        
        If the task is complete:
        
        {
          "thought": "summary",
          "finished": true
        }
        """;


  }
}
