package lin.feng.memory.mapper;

import lin.feng.llm.model.Message;
import lin.feng.llm.model.Role;
import lin.feng.memory.MemoryEntry;
import lin.feng.memory.MemoryEntryMapper;
import lin.feng.memory.model.UserMessageEntry;

import java.util.List;

public class UserMessageMemoryEntryMapper implements MemoryEntryMapper {
  @Override
  public List<Message> map(MemoryEntry memoryEntry) {
    UserMessageEntry userMessageEntry = (UserMessageEntry) memoryEntry;
    Message message = new Message(Role.USER, userMessageEntry.content());
    return List.of(message);
  }

  @Override
  public boolean supports(MemoryEntry memoryEntry) {
    return memoryEntry instanceof UserMessageEntry;
  }
}
