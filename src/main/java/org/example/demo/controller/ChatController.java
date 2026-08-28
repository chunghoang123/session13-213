package org.example.demo.controller;

import lombok.RequiredArgsConstructor;
import org.example.demo.model.ChatRequest;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/chat")
public class ChatController {
    private final ChatClient chatClient;
    @PostMapping
    public String chatMessage(@RequestBody ChatRequest chatRequest) {

        return chatClient.prompt()
                .user(chatRequest.getMessage())
                .advisors(advisorSpec ->
                        advisorSpec.param(
                                "chat_memory_conversation_id",
                                chatRequest.getConversationId()
                        )
                )
                .call()
                .content();
    }
}