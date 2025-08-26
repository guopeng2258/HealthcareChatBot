package com.perry.langchain4j;

import com.perry.langchain4j.assistant.Assistant;
import com.perry.langchain4j.assistant.MemoryAssistant;
import com.perry.langchain4j.assistant.SeparateChatAssistant;
import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.service.AiServices;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;

/**
 * @author perry
 * @description
 * @date 2025/8/25 13:59
 */
@SpringBootTest
public class ChatMemoryTest {

    @Autowired
    private QwenChatModel qwenChatModel;



    @Autowired
    private Assistant assistant;

//    @Autowired
//    private QwenChatModel qwenChatModel;

    @Test
    public void testChatMemory() {

        UserMessage userMessage1 = UserMessage.userMessage("你好，我是perry");
        ChatResponse response1 = qwenChatModel.chat(userMessage1);
        AiMessage aiMessage1 = response1.aiMessage();
        // 输出
        System.out.println(aiMessage1.text());

        UserMessage userMessage2 = UserMessage.userMessage("你知道我是谁么？");
        ChatResponse response2 = qwenChatModel.chat(Arrays.asList(userMessage1,aiMessage1,userMessage2));
        AiMessage aiMessage2 = response2.aiMessage();
        // 输出
        System.out.println(aiMessage2.text());

    }
    @Test
    public void testChatMemory2() {

        MessageWindowChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);

        Assistant assistant = AiServices
                .builder(Assistant.class)
                .chatLanguageModel(qwenChatModel)
                .chatMemory(chatMemory)
                .build();
        String chat1 = assistant.chat("你好,我是perry");
        System.out.println(chat1);

        String chat2 = assistant.chat("你知道我是谁么");
        System.out.println(chat2);

    }

    @Autowired
    private MemoryAssistant memoryAssistant;

    @Test
    public void testChatMemory3() {

        String chat1 = memoryAssistant.chat("你好,我是perry");
        System.out.println(chat1);

        String chat2 = memoryAssistant.chat("你知道我是谁么");
        System.out.println(chat2);

    }

    @Autowired
    private SeparateChatAssistant separateChat;

    @Test
    public void testChatMemory4() {

        String chat1 = separateChat.chat(1,"你好,我是perry");
        System.out.println(chat1);

        String chat2 = separateChat.chat(1,"你知道我是谁么");
        System.out.println(chat2);

        String chat3 = separateChat.chat(2,"你知道我是谁么");
        System.out.println(chat3);

    }
}
