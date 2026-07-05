package lin.feng.memory.mapper;

import lin.feng.llm.model.Message;
import lin.feng.llm.model.Role;
import lin.feng.memory.MemoryEntry;
import lin.feng.memory.MemoryEntryMapper;
import lin.feng.memory.model.ToolResultEntry;
import lin.feng.util.JsonUtil;

import java.util.List;

public class ToolResultEntryMapper implements MemoryEntryMapper {
  @Override
  public boolean supports(MemoryEntry memoryEntry) {
    return memoryEntry instanceof ToolResultEntry;
  }

  @Override
  public List<Message> map(MemoryEntry memoryEntry) {
    ToolResultEntry toolResultEntry = (ToolResultEntry) memoryEntry;
    Message message = new Message(Role.TOOL, JsonUtil.toJson(toolResultEntry));
    return List.of(message);
  }
}
