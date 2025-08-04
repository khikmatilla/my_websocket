package uz.demo.my_websocket.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import uz.demo.my_websocket.dto.Status;

@Getter
@Setter
@Entity
@Table(name = "websocket_user")
public class User {
    @Id
    private String nickName;
    private String fullName;
    @Enumerated(EnumType.STRING)
    private Status status;

}
