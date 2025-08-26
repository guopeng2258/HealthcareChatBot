package com.perry.langchain4j.assistant;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;

import static dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT;

/**
 * @author perry
 * @description
 * @date 2025/8/25 13:56
 */
@AiService(
        wiringMode = EXPLICIT,
        chatModel = "qwenChatModel",
        chatMemoryProvider = "chatMemoryProvider",
        tools = "calculatorTools")
public interface SeparateChatAssistant {

//    @SystemMessage("你是我的好朋友，请用东北话回答问题，今天是{{current_date}}") // 系统消息提示词
    @SystemMessage(fromResource = "system_message.txt") // 系统消息提示词
    String chat(@MemoryId int memoryId, @UserMessage String userMessage);

    @UserMessage("你是我的好朋友，请用粤语回答问题。{{message}}")
    String chat2(@MemoryId int memoryId, @V("message") String userMessage);

    @SystemMessage(fromResource = "system_message3.txt") // 系统消息提示词
    String chat3(
            @MemoryId int memoryId,
            @UserMessage String userMessage,
            @V("age") int age,
            @V("username") String username);
}
