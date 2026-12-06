package com.telusko.coursesupport.config;

import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;

public class ModelConfig
{
    public static GoogleAiGeminiChatModel createModel()
    {
        String apiKey = System.getenv("GEMINI_API_KEY_NEW");

        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException(
                    "Please set GEMINI_API_KEY"
            );
        }

        return GoogleAiGeminiChatModel.builder()
                .apiKey(apiKey)
                .modelName("gemini-3.5-flash")
                .returnThinking(true)
                .sendThinking(true)
                .build();
    }
}