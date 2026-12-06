# AI Course Support Assistant

**A multi-agent AI assistant in Java that answers student questions using live data from a custom-built MCP server.**

A supervisor agent reads each question, routes it to the right specialist agent, and pulls real course data through tools exposed over the Model Context Protocol (MCP). Built with Java, LangChain4j and Gemini, and structured so it can sit behind a Spring Boot REST API.

![opassistance.png](../../Pictures/Screenshots/opassistance.png)

## Why I built this

Most AI demos are a single prompt to a chat model. I wanted to build the pattern real backend systems need: an LLM that **calls business tools**, with the data kept behind a clean interface instead of pasted into prompts. I come from banking software at TCS, where systems must be reliable and auditable, so I built this with that mindset.

## Architecture

```
Student question
      |
 Supervisor agent (LangChain4j + Gemini)
      |-- CourseInfoAgent    -> calls MCP tools for live course data
      |-- CourseAdvisorAgent -> recommends courses
      |-- LearningPlanAgent  -> builds learning plans
                |
        Custom MCP server (Java, stdio, runnable jar)
        - listCourses
        - getCoursePrice(courseName)
        - getCourseDuration(courseName)
```

**Key design decisions**

- **MCP server as a separate process:** business logic is isolated from the AI layer and can be reused by any MCP-compatible client.
- **Supervisor pattern:** one agent decides which specialist handles a request, so each agent has a small, focused job.
- **Config through environment variables:** no secrets or machine paths in code.
- **Single `ask(String)` entry point:** the AI layer has no console dependency, so it plugs into other front ends.

## Tech stack

Java, Maven (Shade plugin), LangChain4j (agentic workflows), MCP Java SDK, Google Gemini API, Spring Boot (integration pattern)

## Quick start

```bash
# 1. Build the MCP server jar
cd mcp-server
mvn package

# 2. Set environment variables
GEMINI_API_KEY=your_key
COURSE_MCP_JAR=path/to/mcp-server/target/mcpserver-1.0-SNAPSHOT.jar

# 3. Run Main in assistant-client
```

Try:
- `What courses are available?`
- `What is the price of the Java course?`
- `How long is the Java course?`

Type `exit` to quit.

## Use it in a Spring Boot application

`CourseSupportService` can be registered as a bean and exposed as an AI-powered endpoint:

```java
@Configuration
public class AiConfig {
    @Bean(destroyMethod = "close")
    public CourseSupportService courseSupportService() {
        return new CourseSupportService();
    }
}

@RestController
@RequestMapping("/api/support")
public class SupportController {
    private final CourseSupportService service;

    public SupportController(CourseSupportService service) {
        this.service = service;
    }

    @PostMapping("/ask")
    public String ask(@RequestBody String question) {
        return service.ask(question);
    }
}
```

## Engineering challenges I solved

| Problem | Cause | Fix |
|---|---|---|
| Client timed out connecting to the MCP server | Server logs written to stdout corrupted the stdio protocol | Moved server logging to stderr |
| Server would not start as a standalone process | No runnable jar | Packaged a fat jar with Maven Shade and a manifest main class |
| `400 missing thought_signature` from Gemini | Thinking models need signatures returned with tool calls | Upgraded LangChain4j and enabled thinking pass-through |
| `403` then `429` errors | Wrong key source, then free-tier daily quota | Fixed key loading, switched models, disabled retries while testing |
| Secrets risk | API key pasted in code | Moved to environment variables and added `.gitignore` |

## Concepts behind the project

- **LLMs and transformers:** tokens, embeddings, self-attention and context windows, and how they affect prompts, cost and limits
- **Tool calling:** how a model selects a tool, builds arguments and uses the result
- **AI agents:** single agents with tools, and supervisor-style multi-agent workflows
- **MCP:** the open standard for connecting AI applications to tools and data

## Roadmap

- [ ] Spring Boot REST API and simple web chat UI
- [ ] Database-backed course data (PostgreSQL) behind the MCP server
- [ ] Conversation memory
- [ ] Automated tests for tools and agent routing
- [ ] Docker setup

## About me

**Dhanya Bhandigadi Nagaraja**: Java and Spring Boot backend engineer with banking software experience at Tata Consultancy Services (BaNCS), now building AI agents, LLM applications and MCP integrations in Java and Python.

Java - Spring Boot - REST APIs - SQL - PostgreSQL - Oracle - Hibernate - Python - Git

Open to Software Engineer, Java Developer and Backend Engineer roles in the Miami-Fort Lauderdale area.

[LinkedIn](https://www.linkedin.com/in/dhanya-bhandigadi-nagaraja-741197212)