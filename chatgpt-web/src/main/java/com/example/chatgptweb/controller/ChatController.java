package com.example.chatgptweb.controller;

import com.example.chatgptweb.dto.ChatRequest;
import com.example.chatgptweb.dto.ChatResponse;
import com.example.chatgptweb.service.ChatService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {
        String reply = chatService.ask(request.getMessage());
        return new ChatResponse(reply);
    }
}
