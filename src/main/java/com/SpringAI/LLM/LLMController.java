package com.SpringAI.LLM;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/ai")
public class LLMController {

    private final ChatClient chatClient;

    public LLMController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @PostMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam("prompt") String request) {
        return ResponseEntity.ok(chatClient.prompt().user(request).call().content());
    }
}
