package lin.feng.memory.mapper;

import lin.feng.llm.model.Message;
import lin.feng.llm.model.Role;
import lin.feng.memory.MemoryEntry;
import lin.feng.memory.MemoryEntryMapper;
import lin.feng.memory.model.AssistantMessageEntry;
import lin.feng.memory.model.UserMessageEntry;

import java.util.List;

public class AssistantMessageMemoryEntryMapper implements MemoryEntryMapper {
  @Override
  public List<Message> map(MemoryEntry memoryEntry) {
    AssistantMessageEntry assistantMessageEntry = (AssistantMessageEntry) memoryEntry;
    Message message = new Message(Role.ASSISTANT, assistantMessageEntry.content());
    return List.of(message);
  }

  @Override
  public boolean supports(MemoryEntry memoryEntry) {
    return memoryEntry instanceof AssistantMessageEntry;
  }
}
