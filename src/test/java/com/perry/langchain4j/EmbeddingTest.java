package com.perry.langchain4j;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.service.spring.AiService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author perry
 * @description
 * @date 2025/8/26 09:53
 */
@SpringBootTest
public class EmbeddingTest {

    @Autowired
    private EmbeddingModel embeddingModel;

    @Test
    public void testEmbedding() {
        Response<Embedding> embedded = embeddingModel.embed("你好");
        System.out.println(embedded.content().vector().length);
        System.out.println(embedded.toString());
    }
}
