package lin.feng.memory.entry;

import lin.feng.memory.MemoryEntry;
import tools.jackson.databind.JsonNode;

import java.time.Instant;

public record ToolCallEntry(
    Instant timestamp,
    String toolName,
    JsonNode arguments
) implements MemoryEntry {
}
