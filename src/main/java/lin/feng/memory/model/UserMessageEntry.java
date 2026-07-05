package lin.feng.memory.entry;

import lin.feng.memory.MemoryEntry;

import java.time.Instant;

public record UserMessageEntry(
    Instant timestamp,
    String content
) implements MemoryEntry {

}
