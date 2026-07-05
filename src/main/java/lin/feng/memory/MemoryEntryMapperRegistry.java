package lin.feng.memory;

import lin.feng.llm.model.Message;

import java.util.List;

public interface MemoryEntryMapperRegistry {
  List<Message> map(MemoryEntry memoryEntry);
}
