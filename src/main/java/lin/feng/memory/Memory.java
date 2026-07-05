package lin.feng.memory;

import java.util.List;

/**
 * Append-only history used by the agent loop.
 *
 * <p>Memory stores user messages, planner tool calls, tool results, and other
 * entries that can later be transformed into model messages.
 */
public interface Memory {

  /**
   * Appends a new entry to the end of memory.
   *
   * @param entry event or message to record
   */
  void append(MemoryEntry entry);

  /**
   * Returns recent entries in chronological order.
   *
   * @return entries selected for the next prompt context
   */
  List<MemoryEntry> recent();

}
