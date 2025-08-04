package uz.demo.my_websocket.uz.service;



import uz.demo.my_websocket.uz.dto.MessageDto;
import uz.demo.my_websocket.uz.dto.MessageRequest;

import java.util.List;

public interface MessageService {
    List<MessageDto> getMessagesWith(Long receiverId);

    MessageDto saveMessage(MessageRequest messageRequest, String sederUsername);

    List<MessageDto> getMessagesBetween(String senderUsername, String receiverUsername);
}
