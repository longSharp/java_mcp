package com.longcm.mcp.client.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author 龙朝敏
 * @describe
 * @create 2025-05-30
 */
@RestController
@RequestMapping("/mcp/client")
public class MCPClientController {

    @Resource
    private OpenAiChatModel openAiChatModel;
    @Resource
    private ToolCallbackProvider toolCallbackProvider;

    @GetMapping("demo1")
    public String demo1(String text) {
        ChatClient chatClient = ChatClient.builder(openAiChatModel)
                .defaultTools(toolCallbackProvider.getToolCallbacks())
                .build();
        ChatClient.CallResponseSpec call = chatClient.prompt(text).call();
        return call.content();
    }
}
