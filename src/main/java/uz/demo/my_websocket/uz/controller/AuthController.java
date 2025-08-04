package uz.demo.my_websocket.uz.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.demo.my_websocket.uz.dto.RegisterDto;
import uz.demo.my_websocket.uz.entity.User;
import uz.demo.my_websocket.uz.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String register(@ModelAttribute RegisterDto dto) {
        userService.register(dto);
        return "redirect:/login";
    }

    @GetMapping("/all")
    public ResponseEntity<List<User>> getAll(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

}
