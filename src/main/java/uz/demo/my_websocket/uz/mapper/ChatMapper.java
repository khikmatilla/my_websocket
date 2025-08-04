package uz.demo.my_websocket.uz.mapper;



import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import uz.demo.my_websocket.uz.dto.ChatDto;
import uz.demo.my_websocket.uz.dto.MessageDto;
import uz.demo.my_websocket.uz.entity.ChatRoom;
import uz.demo.my_websocket.uz.entity.Message;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ChatMapper {

    @Mapping(source = "user1.username", target = "user1")
    @Mapping(source = "user2.username", target = "user2")
    @Mapping(source = "messages", target = "messages")
    ChatDto toDto(ChatRoom chat);

    @Mapping(source = "sender.username", target = "sender")
    @Mapping(source = "receiver.username", target = "receiver")
    MessageDto toDto(Message message);

    List<ChatDto> toDtoList(List<ChatRoom> chats);
}
