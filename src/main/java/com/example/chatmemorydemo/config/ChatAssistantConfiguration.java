package com.example.chatmemorydemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;

@Configuration
public class ChatAssistantConfiguration {
    @Bean
    ChatMemory chatMemory() {
        //In memory chat message storage
        return MessageWindowChatMemory.withMaxMessages(10);
    }
}
