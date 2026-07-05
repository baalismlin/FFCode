package lin.feng.memory;

import lin.feng.llm.model.Message;

import java.util.List;

/**
 * Dispatches memory entries to registered mappers.
 */
public interface MemoryEntryMapperRegistry {

  /**
   * Converts a memory entry using the first mapper that supports it.
   *
   * @param memoryEntry memory entry to convert
   * @return model messages generated from the entry
   */
  List<Message> map(MemoryEntry memoryEntry);
}
