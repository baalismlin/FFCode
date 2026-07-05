package lin.feng.memory;

import lin.feng.llm.model.Message;

import java.util.List;

/**
 * Converts one kind of memory entry into model-facing chat messages.
 */
public interface MemoryEntryMapper {

  /**
   * Reports whether this mapper can convert the supplied entry.
   *
   * @param memoryEntry memory entry to inspect
   * @return true when {@link #map(MemoryEntry)} can handle this entry
   */
  boolean supports(MemoryEntry memoryEntry);

  /**
   * Converts a supported memory entry into one or more chat messages.
   *
   * @param memoryEntry memory entry previously accepted by {@link #supports(MemoryEntry)}
   * @return messages to include in the next prompt
   */
  List<Message> map(MemoryEntry memoryEntry);
}
