package com.perry.langchain4j;

import com.perry.langchain4j.assistant.SeparateChatAssistant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author perry
 * @description
 * @date 2025/8/25 16:14
 */
@SpringBootTest
public class ToolsTest {

    @Autowired
    private SeparateChatAssistant separateChatAssistant;

    @Test
    public void testTools()
    {
        String result = separateChatAssistant.chat(2, "请计算1+1等于几，475695037565的平方根是多少？");
        // 答案：689706.4865
        System.out.println(result);
    }

    @Test
    public void testTools1()
    {
        String result = separateChatAssistant.chat(3, "请计算1+1等于几，475695037565的平方根是多少？");
        // 答案：689706.4865
        System.out.println(result);
    }

}
