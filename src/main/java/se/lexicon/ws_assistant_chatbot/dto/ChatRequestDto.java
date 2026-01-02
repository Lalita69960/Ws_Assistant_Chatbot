package se.lexicon.ws_assistant_chatbot.dto;

import jakarta.validation.constraints.NotBlank;

public record ChatRequestDto(
        @NotBlank(message = "Question must not be empty")
        String question,

        String level   // Beginner | Intermediate | Advanced



) {
}
