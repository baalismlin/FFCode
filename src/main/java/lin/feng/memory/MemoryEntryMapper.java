package lin.feng.memory.mapper;

import lin.feng.llm.Message;
import lin.feng.memory.entry.MemoryEntry;

import java.util.List;

public interface MemoryEntryMapper<T extends MemoryEntry> {
  List<Message> map(T entry);
}
