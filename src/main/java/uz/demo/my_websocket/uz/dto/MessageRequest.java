package uz.demo.my_websocket.uz.dto;

import lombok.Data;

@Data
public class MessageRequest {
    private Long receiverId;
    private String receiverUsername;
    private String content;
    private String username;
}
