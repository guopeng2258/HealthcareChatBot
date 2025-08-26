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
public class PromptTest {

    @Autowired
    private SeparateChatAssistant separateChatAssistant;

    @Test
    public void testPrompt()
    {
        String result = separateChatAssistant.chat(3, "我是谁");
        System.out.println(result);
    }

    @Test
    public void testPrompt1()
    {
        String result = separateChatAssistant.chat(5, "今天几号");
        System.out.println(result);
    }

    @Test
    public void testPrompt2()
    {
        String answer1 = separateChatAssistant.chat2(10, "我是环环");
        System.out.println(answer1);
        String answer2 = separateChatAssistant.chat2(10, "我是谁");
        System.out.println(answer2);
    }

    @Test
    public void testPrompt3()
    {
        String username = "翠花";
        int age = 18;
        String answer1 = separateChatAssistant.chat3(30, "我是谁了的，我多大了", age, username);
        System.out.println(answer1);
    }

}
