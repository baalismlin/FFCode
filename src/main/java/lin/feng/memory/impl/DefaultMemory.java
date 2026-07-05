package lin.feng.memory.impl;

import lin.feng.memory.Memory;
import lin.feng.memory.MemoryEntry;

import java.util.ArrayList;
import java.util.List;

public class DefaultMemory implements Memory {
  private final List<MemoryEntry> memoryEntries;

  public DefaultMemory() {
    this.memoryEntries = new ArrayList<>();
  }

  @Override
  public void append(MemoryEntry entry) {

  }

  @Override
  public List<MemoryEntry> recent() {
    return List.of();
  }
}
