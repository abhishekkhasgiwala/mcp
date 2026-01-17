package org.example.mcp;

public record McpToolRequest(
        String toolName,
        String payload
) {}