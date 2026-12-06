package com.telusko.coursesupport.config;

import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.mcp.client.DefaultMcpClient;
import dev.langchain4j.mcp.client.McpClient;
import dev.langchain4j.mcp.client.transport.McpTransport;
import dev.langchain4j.mcp.client.transport.stdio.StdioMcpTransport;

import java.util.List;

public class McpClientConfig
{
    public static McpClient createClient() {

        String jarPath = System.getenv("COURSE_MCP_JAR");

        if (jarPath == null || jarPath.isBlank()) {
            throw new IllegalStateException(
                    "Please set COURSE_MCP_JAR to the MCP server JAR path"
            );
        }

        McpTransport transport = StdioMcpTransport.builder()
                .command(List.of("java", "-jar", jarPath))
                .logEvents(true)
                .build();

        return DefaultMcpClient.builder()
                .key("course-mcp-server")
                .transport(transport)
                .build();
    }

    // WHAT: Expose the MCP server's tools to an AI agent.
    public static McpToolProvider createToolProvider(McpClient client) {

        return McpToolProvider.builder()
                .mcpClients(client)
                .build();
    }
}