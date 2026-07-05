package lin.feng.memory;

import lin.feng.llm.model.Message;
import tools.jackson.databind.ObjectWriter;

import java.util.List;

public interface MemoryEntryMapper {
  boolean supports(MemoryEntry memoryEntry);
  List<Message> map(MemoryEntry memoryEntry);
}
