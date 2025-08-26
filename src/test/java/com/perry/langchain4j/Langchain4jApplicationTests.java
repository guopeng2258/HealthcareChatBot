package com.perry.langchain4j;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.community.model.dashscope.WanxImageModel;
import dev.langchain4j.data.image.Image;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.output.Response;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class Langchain4jApplicationTests {

//    @Test
//    public void testGPTDemo(){
//        // 初始化模型
//        OpenAiChatModel model = OpenAiChatModel
//                .builder()
//                .baseUrl("http://langchain4j.dev/demo/openai/v1")
//                .apiKey("demo")
//                .modelName("gpt-4o-mini")
//                .build();
//        String chat = model.chat("请写一个关于机器学习的小文章");
//        System.out.println(chat);
//        assertNotNull(chat);
//    }

    @Autowired
    private OpenAiChatModel openAiChatModel;


    @Test
    public void testSpringBoot(){
        String answer = openAiChatModel.chat("你好,你是");
        System.out.println("Chat response: " + answer);
        assertNotNull(answer);
 }

    @Autowired
    private QwenChatModel qwenChatModel;

    @Test
    public void testDashScopeMax(){
        String answer = qwenChatModel.chat("你好,你是");
        System.out.println("Chat response: " + answer);
        assertNotNull(answer);
    }

    @Test
    public void testDashScopeWanx(){
        WanxImageModel model = WanxImageModel.builder()
                .apiKey(System.getenv("DASH_SCOPE_API_KEY"))
                .modelName("wanx2.1-t2i-plus")
                .build();

        Response<Image> generated = model.generate("一个中国sized的图片");

        System.out.println(generated.content().url());
    }

}

