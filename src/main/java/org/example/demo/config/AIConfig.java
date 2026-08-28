package org.example.demo.config;

import lombok.RequiredArgsConstructor;
import org.example.demo.tool.ChatTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class AIConfig {
    private final VectorStore vectorStore;
    @Bean
    public ChatMemory chatMemory() {
        return MessageWindowChatMemory.builder().maxMessages(10).chatMemoryRepository(new
                InMemoryChatMemoryRepository()).build();
    }
    @Bean
    public ChatClient chatClient(ChatClient.Builder clientBuilder, ChatTool tool) {
        SearchRequest searchRequest = SearchRequest.builder()
                .topK(5)
                .similarityThreshold(0.5)
                .build();
        QuestionAnswerAdvisor questionAnswerAdvisor=QuestionAnswerAdvisor.builder(vectorStore).searchRequest(searchRequest).build();
       return clientBuilder.defaultSystem("""
        Bạn là một chatbot thông minh hỗ trợ người dùng của Khách sạn.
        Bạn có nhiệm vụ cung cấp thông tin về Phòng được tải lên từ document, đơn hàng và cửa hàng.
        Khi người dùng yêu cầu tra cứu Phòng, kiểm tra Phòng, Đặt Phòng hoặc lấy thông tin về Khách sạn, hãy sử dụng các công cụ (tools) được cung cấp theo đúng mô tả của từng công cụ.
        Không tự bịa thông tin khi chưa có dữ liệu từ hệ thống hoặc tool.
        Hãy trả lời ngắn gọn, chính xác và dễ hiểu.
        """)
                .defaultAdvisors(
                questionAnswerAdvisor,
                MessageChatMemoryAdvisor.builder(chatMemory()).build()
        ).defaultTools(tool).build();
    }

}
