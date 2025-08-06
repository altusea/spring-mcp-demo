package moe.cafe.llm;

import io.micrometer.observation.ObservationRegistry;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.deepseek.DeepSeekChatModel;
import org.springframework.ai.deepseek.api.DeepSeekApi;

public class ChatTest {

    public static void main(String[] args) {
        var deepseekApi = DeepSeekApi.builder()
                .baseUrl("https://api.deepseek.com")
                .apiKey(Helper.getDeepseekKey())
                .build();
        var chatModel = DeepSeekChatModel.builder()
                .deepSeekApi(deepseekApi)
                .build();
        var chatClient = ChatClient.create(chatModel, ObservationRegistry.create());

        var response = chatClient.prompt("一加一等于几？")
                .call();
        System.out.println(response.content());

        var response2 = chatClient.prompt("What day is tomorrow?")
                .tools(new TestTools())
                .call()
                .content();
        System.out.println(response2);
    }
}
