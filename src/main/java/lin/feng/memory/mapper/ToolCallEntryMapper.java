package lin.feng.memory.mapper;

import lin.feng.llm.model.Message;
import lin.feng.llm.model.Role;
import lin.feng.memory.MemoryEntry;
import lin.feng.memory.MemoryEntryMapper;
import lin.feng.memory.model.ToolCallEntry;
import lin.feng.util.JsonUtil;

import java.util.List;

public class ToolCallEntryMapper implements MemoryEntryMapper {

  @Override
  public boolean supports(MemoryEntry memoryEntry) {
    return memoryEntry instanceof ToolCallEntry;
  }

  @Override
  public List<Message> map(MemoryEntry memoryEntry) {
    ToolCallEntry toolCallEntry = (ToolCallEntry) memoryEntry;
    Message message = new Message(Role.TOOL, JsonUtil.toJson(toolCallEntry));
    return List.of(message);
  }
}
