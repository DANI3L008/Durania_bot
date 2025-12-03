package com.duran.ia.controller;

import com.duran.ia.orchestrator.ChatOrchestrator;
import com.duran.ia.model.MessageDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebChatController {

    private final ChatOrchestrator orchestrator;

    public WebChatController(ChatOrchestrator orchestrator) {
        this.orchestrator = orchestrator;
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/static/chat.html";
    }

    // Endpoint que llama la UI (AJAX)
    @PostMapping("/api/message")
    @ResponseBody
    public ResponseEntity<String> message(@RequestBody MessageDTO dto) {
        String reply = orchestrator.handleMessage("web", dto.getFrom(), dto.getText());
        return ResponseEntity.ok(reply);
    }
}
