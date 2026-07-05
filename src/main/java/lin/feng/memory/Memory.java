package lin.feng.memory;

import java.util.List;

public interface Memory {

  void append(MemoryEntry entry);

  List<MemoryEntry> recent();

}
