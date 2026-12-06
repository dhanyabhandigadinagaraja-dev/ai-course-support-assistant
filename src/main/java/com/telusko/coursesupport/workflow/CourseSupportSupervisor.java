package com.telusko.coursesupport.workflow;
import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.V;
public interface CourseSupportSupervisor
{
    @Agent
    String handle(@V("request") String request);
}