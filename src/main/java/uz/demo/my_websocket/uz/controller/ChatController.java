package uz.demo.my_websocket.uz.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uz.demo.my_websocket.uz.dto.ChatDto;
import uz.demo.my_websocket.uz.service.ChatService;

import java.util.List;

@RestController
@RequestMapping("/api/chats")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/my")
    public ResponseEntity<List<ChatDto>> getMyChats(Authentication authentication) {
        String username = authentication.getName(); // Spring Security orqali foydalanuvchi nomi
        return ResponseEntity.ok(chatService.getChatsForUser(username));
    }
}

