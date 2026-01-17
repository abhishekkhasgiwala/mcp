package org.example.mcp;

public record McpToolResponse(
        String toolName,
        Object result
) {}