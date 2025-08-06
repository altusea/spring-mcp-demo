package moe.cafe.llm;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.deepseek.DeepSeekChatModel;
import org.springframework.ai.deepseek.api.DeepSeekApi;

public class ChatTest {

    public static void main(String[] args) {
        var deepseekApi = DeepSeekApi.builder()
                .baseUrl("https://api.deepseek.com")
                .apiKey("sk-941d71e48477482f929cf75540c54c4d")
                .build();
        var chatModel = DeepSeekChatModel.builder()
                .deepSeekApi(deepseekApi)
                .build();
        var chatClient = ChatClient.create(chatModel);

        var response = chatClient.prompt("一加一等于几？")
                .call();
        System.out.println(response.content());
    }
}
