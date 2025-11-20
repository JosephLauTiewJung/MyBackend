package org.example.springbootdemo.api;

import org.example.springbootdemo.entities.Users;
import org.example.springbootdemo.models.Response;
import org.example.springbootdemo.repositories.UsersRepo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserRestController {
    private UsersRepo usersRepo;
    public UserRestController(UsersRepo usersRepo) {
        this.usersRepo = usersRepo;
    }

    @GetMapping("/get-user")
    public ResponseEntity<Users> getUser(@RequestParam String username) {
        Users user = usersRepo.findByName(username);
        System.out.println(user);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(user);
    }

    @PostMapping("/create-user")
    public ResponseEntity<Users> createUser(@RequestBody Users users) {
        Users user = usersRepo.findByName(users.getName());
        if (user != null) {
            System.out.println("user already exists");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(users);
        }

        Users save = usersRepo.save(users);
        return ResponseEntity.ok(users);
    }
}
