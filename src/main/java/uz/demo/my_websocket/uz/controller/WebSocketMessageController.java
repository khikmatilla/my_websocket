package uz.demo.my_websocket.uz.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import uz.demo.my_websocket.uz.dto.MessageDto;
import uz.demo.my_websocket.uz.dto.MessageRequest;
import uz.demo.my_websocket.uz.service.MessageService;

@org.springframework.stereotype.Controller
@RequiredArgsConstructor
public class WebSocketMessageController {

    private final SimpMessagingTemplate messagingTemplate;
    private final MessageService messageService;

    @MessageMapping("/chat")
    public void sendMessage(MessageRequest messageRequest ) {

        //String senderUsername = authentication.getName();


        MessageDto savedMessage = messageService.saveMessage(messageRequest, messageRequest.getUsername());

        String queueName = "/queue/messages";
        messagingTemplate.convertAndSendToUser(
                messageRequest.getReceiverUsername(),
                queueName,
                savedMessage
        );
    }
}
// messagingTemplate.convertAndSendToUser(
//        messageRequest.getReceiverUsername(),
//                "/queue/messages",
//                        messageRequest.getContent()
//        );