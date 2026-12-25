package com.example.demo.Service;

import com.example.demo.DTO.ChatMessage;
import com.example.demo.DTO.ChatRequest;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class AiService {

    private final ChatClient chatClient;

    public AiService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String getReply(ChatRequest request) {

        StringBuilder conversation = new StringBuilder();

        for (ChatMessage message : request.getHistory()) {

            if (message.getContent() == null) {
                continue;
            }

            if ("user".equals(message.getRole())) {

                conversation.append("User: ")
                        .append(message.getContent())
                        .append("\n");

            } else if ("assistant".equals(message.getRole())) {

                conversation.append("Assistant: ")
                        .append(message.getContent())
                        .append("\n");
            }
        }

        String reply = chatClient.prompt()
                .system("You are a helpful AI assistant. Use the previous conversation to understand the user's context.")
                .user(conversation.toString())
                .call()
                .content();

        return reply;

    }
}
