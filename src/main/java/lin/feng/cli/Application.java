package lin.feng.cli;

import lin.feng.runtime.AgentRuntime;
import lin.feng.runtime.impl.DefaultAgentRuntime;

public class Application {
  public static void main(String[] args) {
    AgentRuntime agentRuntime = new DefaultAgentRuntime();
    agentRuntime.run(args[0]);
  }
}
