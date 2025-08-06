package moe.cafe.llm;

import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.transport.WebFluxSseClientTransport;
import org.springframework.web.reactive.function.client.WebClient;

public class McpClientTest {

    public static void main(String[] args) {
        var webClientBuilder = WebClient.builder();
        var clientTransport = WebFluxSseClientTransport.builder(webClientBuilder)
                .build();
        var mcpClient = McpClient.async(clientTransport)
                .build();
    }
}
