package com.telusko.coursesupport.agent;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface CourseAdvisorAgent
{
    @Agent(
            description = "Recommends a technical course based on a student's background",
            outputKey = "recommendation"
    )
    @UserMessage("""
            You are a technical course advisor.

            Student request: {{request}}

            Recommend ONE suitable technical topic
            based on the student's experience.

            Explain the recommendation in 2 sentences.

            Do not invent course prices or availability.
            """)
    String recommend(@V("request") String request);
}