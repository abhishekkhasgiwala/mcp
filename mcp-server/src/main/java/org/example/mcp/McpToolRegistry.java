package org.example.mcp;

import jakarta.annotation.PostConstruct;
import org.example.tools.GetCaseSummaryTool;
import org.example.tools.McpTool;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class McpToolRegistry {

    private final Map<String, McpTool> tools;

    public McpToolRegistry(List<McpTool> toolList) {
        this.tools = toolList.stream()
                .collect(Collectors.toMap(McpTool::name, tool -> tool));
    }

    public McpTool getTool(String name) {
        return tools.get(name);
    }
}