package com.telusko.coursesupport.agent;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface CourseInfoAgent
{
    @Agent(
            description = """
                    Retrieves available courses, course prices,
                    and course durations using MCP tools.
                    Use this agent for factual course information.
                    """,
            outputKey = "courseInfo"
    )
    @UserMessage("""
            You are a course information assistant.

            Student request: {{request}}

            You have access to MCP tools for:
            - Listing courses
            - Finding course prices
            - Finding course durations

            Use the relevant tools to answer the request.

            Never invent course names, prices or durations.
            If information is unavailable, say so clearly.
            """)
    String getCourseInfo(@V("request") String request);
}