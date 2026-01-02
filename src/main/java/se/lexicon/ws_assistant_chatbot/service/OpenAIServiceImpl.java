package se.lexicon.ws_assistant_chatbot.service;

import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.stereotype.Service;

@Service
public class OpenAIServiceImpl implements OpenAIService {

    private final OpenAiChatModel openAiChatModel;

    public OpenAIServiceImpl(OpenAiChatModel openAiChatModel) {
        this.openAiChatModel = openAiChatModel;
    }

    @Override
    public String askQuestion(String question, String level) {
        if (question == null || question.trim().isEmpty()) {
            throw new IllegalArgumentException("Question cannot be null or empty");
        }

        if (level == null || level.isBlank()) {
            level = "Beginner";
        }

        // 1️⃣ System message defines the assistant's identity and behavior
        SystemMessage systemMessage = SystemMessage.builder()
                .text("""
                        You are a Java Tutor Assistant named LEXBOT.
                        You provide answers based on user's expertise level:
                        - Beginner: simple explanations and terminology
                        - Intermediate: code examples ONLY
                        - Advanced: deeper concepts, trade-offs, and optimizations
                        Always stay strictly within Java and Spring topics.
                        """)
                .build();

        // 2️⃣ User message contains the actual question + level
        UserMessage userMessage = UserMessage.builder()
                .text("Level: " + level + "\nQuestion: " + question)
                .build();

        // 3️⃣ Build Prompt with chat options (model + temperature)
        Prompt prompt = Prompt.builder()
                .messages(systemMessage, userMessage)
                .chatOptions(ChatOptions.builder()
                        .model("gpt-4.1-mini")   // or gpt-4o-mini if preferred
                        .temperature(0.3)
                        .build())
                .build();

        // 4️⃣ Send to OpenAiChatModel and get response
        ChatResponse chatResponse = openAiChatModel.call(prompt);
        Generation result = chatResponse.getResult();

        return result != null ? result.getOutput().getText() : "No response generated";
    }
}
