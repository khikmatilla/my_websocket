package uz.demo.my_websocket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.demo.my_websocket.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {
    Optional<Object> findByNickName(String nickName);
}