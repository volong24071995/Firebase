package com.example.firebase;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private FirestoreService firestoreService;

    @PostMapping("/{id}")
    public ResponseEntity<?> createUser(@PathVariable String id, @RequestParam String name) throws Exception {
        String updateTime = firestoreService.saveUser(id, name);
        return ResponseEntity.ok("User saved at " + updateTime);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable String id) throws Exception {
        Map<String, Object> user = firestoreService.getUser(id);
        return ResponseEntity.ok(user);
    }
}
