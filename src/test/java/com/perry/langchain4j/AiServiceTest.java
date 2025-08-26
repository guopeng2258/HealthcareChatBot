package com.perry.langchain4j;

import com.perry.langchain4j.assistant.Assistant;
import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.service.AiServices;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author perry
 * @description
 * @date 2025/8/25 13:59
 */
@SpringBootTest
public class AiServiceTest {

    @Autowired
    private QwenChatModel qwenChatModel;

    @Test
    public void testChat() {
        Assistant assistant = AiServices.create(
                Assistant.class,
                qwenChatModel
        );
        String result = assistant.chat("你好,你是");
        System.out.println(result);
    }

    @Autowired
    private Assistant assistant;

    @Test
    public void testChat2() {

        String result = assistant.chat("你好,你是");
        System.out.println(result);
    }
}
