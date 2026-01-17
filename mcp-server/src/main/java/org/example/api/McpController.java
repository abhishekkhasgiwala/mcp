package org.example.api;

import org.example.mcp.McpToolRegistry;
import org.example.mcp.McpToolRequest;
import org.example.mcp.McpToolResponse;
import org.example.tools.McpTool;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mcp")
public class McpController {

    private final McpToolRegistry registry;

    public McpController(McpToolRegistry registry) {
        this.registry = registry;
    }

    @PostMapping("/tool")
    public McpToolResponse executeTool(@RequestBody McpToolRequest request) {

        McpTool tool = registry.getTool(request.toolName());
        if (tool == null) {
            throw new IllegalArgumentException("Unknown tool: " + request.toolName());
        }

        Object result = tool.execute(request.payload());
        return new McpToolResponse(request.toolName(), result);
    }
}
