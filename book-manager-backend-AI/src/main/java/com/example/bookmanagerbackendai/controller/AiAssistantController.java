package com.example.bookmanagerbackendai.controller;

import com.example.bookmanagerbackendai.service.AiAssistantService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
public class AiAssistantController {

    private final AiAssistantService aiAssistantService;

    public AiAssistantController(AiAssistantService aiAssistantService) {
        this.aiAssistantService = aiAssistantService;
    }

    /**
     * 自然语言指令接口
     * @param instruction 用户指令，例如 "添加一本《Spring Boot实战》，作者Craig Walls，ISBN 9787115481234，分类ID 2"
     * @return AI 执行结果
     */
    @GetMapping("/operation")
    public String execute(@RequestParam String instruction) {
        return aiAssistantService.chat(instruction);
    }
}