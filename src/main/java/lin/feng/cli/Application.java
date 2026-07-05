package lin.feng.cli;

import lin.feng.llm.LLMClient;
import lin.feng.llm.impl.GeminiClient;
import lin.feng.memory.Memory;
import lin.feng.memory.MemoryEntryMapper;
import lin.feng.memory.MemoryEntryMapperRegistry;
import lin.feng.memory.impl.DefaultMemory;
import lin.feng.memory.impl.DefaultMemoryEntryMapperRegistry;
import lin.feng.memory.mapper.AssistantMessageEntryMapper;
import lin.feng.memory.mapper.ToolCallEntryMapper;
import lin.feng.memory.mapper.ToolResultEntryMapper;
import lin.feng.memory.mapper.UserMessageEntryMapper;
import lin.feng.planner.ContextBuilder;
import lin.feng.planner.Planner;
import lin.feng.planner.impl.DefaultContextBuilder;
import lin.feng.planner.impl.DefaultPlanner;
import lin.feng.runtime.AgentRuntime;
import lin.feng.runtime.impl.DefaultAgentRuntime;
import lin.feng.tool.Tool;
import lin.feng.tool.ToolExecutor;
import lin.feng.tool.ToolRegistry;
import lin.feng.tool.impl.DefaultToolExecutor;
import lin.feng.tool.impl.DefaultToolRegistry;
import lin.feng.tool.tool.ReadFileTool;
import lin.feng.workspace.Workspace;
import lin.feng.workspace.impl.LocalWorkspace;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Application {
  public static void main(String[] args) {
    Path root = Path.of(args[0]);

    LLMClient llmClient = new GeminiClient();

    Planner planner = new DefaultPlanner(llmClient);
    Tool readFileTool = new ReadFileTool();
    List<Tool> tools = new ArrayList<>();
    tools.add(readFileTool);
    ToolRegistry toolRegistry = new DefaultToolRegistry(tools);

    Workspace workspace = new LocalWorkspace(root);

    ToolExecutor toolExecutor = new DefaultToolExecutor(toolRegistry, workspace);

    AssistantMessageEntryMapper assistantMessageEntryMapper = new AssistantMessageEntryMapper();
    ToolCallEntryMapper toolCallEntryMapper = new ToolCallEntryMapper();
    ToolResultEntryMapper toolResultEntryMapper = new ToolResultEntryMapper();
    UserMessageEntryMapper userMessageEntryMapper = new UserMessageEntryMapper();
    List<MemoryEntryMapper> mappers = new ArrayList<>();
    mappers.add(assistantMessageEntryMapper);
    mappers.add(toolCallEntryMapper);
    mappers.add(toolResultEntryMapper);
    mappers.add(userMessageEntryMapper);
    MemoryEntryMapperRegistry mapperRegistry = new DefaultMemoryEntryMapperRegistry(mappers);

    ContextBuilder contextBuilder = new DefaultContextBuilder(toolRegistry, mapperRegistry);

    Memory memory = new DefaultMemory();

    AgentRuntime agentRuntime = new DefaultAgentRuntime(planner, toolExecutor, workspace, contextBuilder, memory);
    agentRuntime.run(args[1]);
  }
}
