package uz.demo.my_websocket.uz.mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import uz.demo.my_websocket.uz.dto.MessageDto;
import uz.demo.my_websocket.uz.entity.Message;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MessageMapper {
    @Mapping(target = "sender", source = "sender.username")
    @Mapping(target = "receiver", source = "receiver.username")
    MessageDto toDto(Message message);
    List<MessageDto> toDtoList(List<Message> messages);
}
