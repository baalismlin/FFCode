package lin.feng.memory;

import java.time.Instant;

/**
 * Base type for timestamped events stored in agent memory.
 */
public interface MemoryEntry {

  /**
   * Returns the time this memory entry was created.
   *
   * @return creation timestamp
   */
  Instant timestamp();
}
