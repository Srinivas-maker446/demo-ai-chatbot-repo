package com.example.demo.Controller;

import com.example.demo.DTO.ChatMessage;
import com.example.demo.DTO.ChatRequest;

import com.example.demo.Service.AiService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class AiController {

    private final ChatClient chatClient;
    private AiService aiService;

    public AiController(ChatClient chatClient, AiService aiService) {
        this.chatClient = chatClient;
        this.aiService=aiService;
    }

    @PostMapping("/get")
    public String getReply(@RequestBody ChatRequest request) {


       return aiService.getReply(request);
//        StringBuilder conversation = new StringBuilder();
//
//        for (ChatMessage message : request.getHistory()) {
//
//            if (message.getContent() == null) {
//                continue;
//            }
//
//            if ("user".equals(message.getRole())) {
//
//                conversation.append("User: ")
//                        .append(message.getContent())
//                        .append("\n");
//
//            } else if ("assistant".equals(message.getRole())) {
//
//                conversation.append("Assistant: ")
//                        .append(message.getContent())
//                        .append("\n");
//            }
//        }
//
//        String reply = chatClient.prompt()
//                .system("You are a helpful AI assistant. Use the previous conversation to understand the user's context.")
//                .user(conversation.toString())
//                .call()
//                .content();
//
//        return reply;

    }
}