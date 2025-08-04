package uz.demo.my_websocket.uz.service;


import org.springframework.stereotype.Service;
import uz.demo.my_websocket.uz.dto.ChatDto;
import uz.demo.my_websocket.uz.entity.ChatRoom;
import uz.demo.my_websocket.uz.mapper.ChatMapper;
import uz.demo.my_websocket.uz.repository.ChatRoomRepository;
import uz.demo.my_websocket.uz.repository.UserRepository;

import java.util.List;

@Service
public class ChatService {

    private final ChatRoomRepository chatRepository;
    private final UserRepository userRepository;
    private final ChatMapper chatMapper;

    public ChatService(ChatRoomRepository chatRepository, UserRepository userRepository, ChatMapper chatMapper) {
        this.chatRepository = chatRepository;

        this.userRepository = userRepository;
        this.chatMapper = chatMapper;
    }

    public List<ChatDto> getChatsForUser(String username) {
        List<ChatRoom> allByUsername = chatRepository.findAllByUsername(username);
        return chatMapper.toDtoList(allByUsername);
    }
}

