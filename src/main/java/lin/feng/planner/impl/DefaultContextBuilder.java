package lin.feng.planner;

import lin.feng.llm.Message;
import lin.feng.llm.Role;
import lin.feng.memory.MemoryEntryMapper;
import lin.feng.memory.MemoryEntryMapperRegistry;
import lin.feng.memory.Memory;
import lin.feng.memory.MemoryEntry;
import lin.feng.runtime.UserTask;
import lin.feng.tool.Tool;
import lin.feng.tool.ToolRegistry;
import lin.feng.tool.ToolSpec;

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
    String systemPrompt = "";

    List<Message> messages = new ArrayList<>();
    List<MemoryEntry> memoryEntries = memory.recent();

    for (var memoryEntry : memoryEntries) {
      MemoryEntryMapper<? extends MemoryEntry> memoryEntryMapper = memoryEntryMapperRegistry.get(memoryEntry.getClass());
      messages.addAll();
    }

    Message message = new Message(Role.USER, task.task());
    messages.add(message);

    List<ToolSpec> toolSpecs = toolRegistry.list().stream().map(Tool::spec).toList();

    PromptContext promptContext = new PromptContext(systemPrompt,messages,toolSpecs);

    return promptContext;
  }
}
