package com.telusko.coursesupport.service;

import com.telusko.coursesupport.agent.CourseAdvisorAgent;
import com.telusko.coursesupport.agent.CourseInfoAgent;
import com.telusko.coursesupport.agent.LearningPlanAgent;
import com.telusko.coursesupport.config.McpClientConfig;
import com.telusko.coursesupport.config.ModelConfig;
import com.telusko.coursesupport.workflow.CourseSupportSupervisor;
import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.mcp.client.McpClient;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;

public class CourseSupportService implements AutoCloseable {

    private final McpClient mcpClient;
    private final CourseSupportSupervisor supervisor;

    public CourseSupportService()
    {
        GoogleAiGeminiChatModel model = ModelConfig.createModel();
        mcpClient=McpClientConfig.createClient();

        McpToolProvider toolProvider = McpClientConfig.createToolProvider(mcpClient);

        CourseAdvisorAgent advisorAgent =
                AgenticServices.agentBuilder(CourseAdvisorAgent.class)
                        .chatModel(model)
                        .build();

        LearningPlanAgent planAgent =
                AgenticServices.agentBuilder(LearningPlanAgent.class)
                        .chatModel(model)
                        .build();

        CourseInfoAgent infoAgent =
                AgenticServices.agentBuilder(CourseInfoAgent.class)
                        .chatModel(model)
                        .toolProvider(toolProvider)
                        .build();

        supervisor=AgenticServices.supervisorBuilder(CourseSupportSupervisor.class)
                .chatModel(model)
                .subAgents(advisorAgent, planAgent, infoAgent)
                .build();


    }

    public String ask(String question) {

        if (question == null || question.isBlank()) {
            return "Please enter a question.";
        }

        return supervisor.handle(question);
    }

    @Override
    public void close() throws Exception {
        mcpClient.close();
    }
}