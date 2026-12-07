package com.se.cps.e7c.enable.mcpclientdemo.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mcp-client-demo")
public class McpClientDemoController {

    private final ChatClient chatClient;

    public McpClientDemoController(ChatClient.Builder chatClientBuilder, ToolCallbackProvider toolCallbackProvider) {
        this.chatClient = chatClientBuilder
                .defaultTools(toolCallbackProvider)
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .build();
    }

    @GetMapping("/chat")
    public String chat(@RequestParam("q") String query) {
        String model = this.chatClient.prompt().user(query).call().chatClientResponse().chatResponse().getMetadata().getModel();
        IO.println("Model used: " + model);
        return this.chatClient.prompt().user(query).call().content();
    }
}
