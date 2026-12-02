package ra.orderservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    @GetMapping
    public ResponseEntity<List<String>> getAllUsers() {
        // Sample data for demonstration purposes
        List<String> users = List.of("User 1", "User 2", "User 3");
        return ResponseEntity.ok(users);
    }
}
