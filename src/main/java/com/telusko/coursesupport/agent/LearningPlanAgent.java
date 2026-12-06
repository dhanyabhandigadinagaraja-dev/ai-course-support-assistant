package com.telusko.coursesupport.agent;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface LearningPlanAgent
{
    @Agent(
            description = "Creates a four-week learning plan for a technical topic",
            outputKey = "learningPlan"
    )
    @UserMessage("""
            You are a technical learning plan creator.

            Student request: {{request}}

            Create a practical four-week learning plan.

            For each week include:
            - Main topic
            - Practice activity

            Keep the response concise.
            """)
    String createPlan(@V("request") String request);
}