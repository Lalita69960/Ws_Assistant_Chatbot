package se.lexicon.ws_assistant_chatbot.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import se.lexicon.ws_assistant_chatbot.dto.ChatRequestDto;
import se.lexicon.ws_assistant_chatbot.dto.ChatResponseDto;
import se.lexicon.ws_assistant_chatbot.service.OpenAIService;

@RestController
@RequestMapping("/api/chat")
public class OpenAIController {

    private final OpenAIService openAIService;

    public OpenAIController(OpenAIService openAIService) {
        this.openAIService = openAIService;
    }

    @PostMapping
    public ChatResponseDto chat(@Valid @RequestBody ChatRequestDto request) {

        String answer = openAIService.askQuestion(
                request.question(),
                request.level()
        );

        return new ChatResponseDto(answer);
    }


}
