package com.perry.langchain4j;

import com.perry.langchain4j.domain.ChatMessages;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

/**
 * @author perry
 * @description 测试mongo curd
 * @date 2025/8/25 15:44
 */
@SpringBootTest
public class MongoCrudTest {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Test
    public void testInsert() {
//        mongoTemplate.insert(new ChatMessages(1L, "聊天记录"));
    }

    @Test
    public void testInsert2() {
        ChatMessages chatMessages = new ChatMessages();
        chatMessages.setContent("聊天记录列表");
        mongoTemplate.insert(chatMessages);
    }

    @Test
    public void testFind() {
        ChatMessages chatMessages = mongoTemplate.findById("68ac15e58f58846fa36e8b8d", ChatMessages.class);
        System.out.println(chatMessages);
    }

    @Test
    public void testUpdate() {
        Criteria criteria = Criteria.where("_id").is("100");
        Query query = Query.query(criteria);
        Update update = new Update();
        update.set("content", "新的聊天列表");
        mongoTemplate.upsert(query, update, ChatMessages.class);
    }

    @Test
    public void testDelete() {
        Criteria criteria = Criteria.where("_id").is("100");
        Query query = Query.query(criteria);
        mongoTemplate.remove(query, ChatMessages.class);
    }

}
