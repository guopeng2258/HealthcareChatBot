package com.perry.langchain4j.config;

import com.perry.langchain4j.store.MongoChatMemoryStore;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.store.memory.chat.InMemoryChatMemoryStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author perry
 * @description 隔离会话配置 ChatMemoryProvider配置
 * @date 2025/8/25 15:09
 */
@Configuration
public class SeparateChatAssistantConfig {

    @Autowired
    private MongoChatMemoryStore mongoChatMemoryStore;

    @Bean
    public ChatMemoryProvider chatMemoryProvider() {
        return memoryId ->
                MessageWindowChatMemory
                        .builder()
                        .id(memoryId)
                        .maxMessages(10)
//                        .chatMemoryStore(new InMemoryChatMemoryStore())
                        .chatMemoryStore(mongoChatMemoryStore)
                        .build();
    }

}
