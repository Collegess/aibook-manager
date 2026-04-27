package com.example.bookmanagerbackendai.service;

import com.example.bookmanagerbackendai.ai.tool.AddBookTool;
import com.example.bookmanagerbackendai.ai.tool.AddCategoryTool;
import com.example.bookmanagerbackendai.ai.tool.DeleteBookTool;
import com.example.bookmanagerbackendai.ai.tool.SearchBooksTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AiAssistantService {

    private final ChatClient chatClient;

    public AiAssistantService(@Value("${spring.ai.openai.api-key}") String apiKey,
                              @Value("${spring.ai.openai.base-url}") String baseUrl,
                              @Value("${spring.ai.openai.chat.options.model}") String model,
                              AddBookTool addBookTool,
                              SearchBooksTool searchBooksTool,
                              DeleteBookTool deleteBookTool,
                              AddCategoryTool addCategoryTool) {
        // 1. 构建 OpenAI API 客户端
        OpenAiApi openAiApi = new OpenAiApi(baseUrl, apiKey);

        // 2. 构建 ChatOptions，设置模型名称
        OpenAiChatOptions chatOptions = OpenAiChatOptions.builder()
                .model(model)
                .build();

        // 3. 构建 ChatModel（使用配置的模型）
        OpenAiChatModel chatModel = OpenAiChatModel.builder()
                .openAiApi(openAiApi)
                .defaultOptions(chatOptions)
                .build();

        // 4. 构建 ChatClient 并注册所有工具（使用 @Tool 注解的 bean）
        this.chatClient = ChatClient.builder(chatModel)
                .defaultTools(addBookTool, searchBooksTool, deleteBookTool, addCategoryTool)
                .build();
    }

    public String chat(String userMessage) {
        return chatClient.prompt(userMessage)
                .call()
                .content();
    }
}