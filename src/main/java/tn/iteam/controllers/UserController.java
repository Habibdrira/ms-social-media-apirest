package tn.iteam.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.iteam.models.UserDetails;
import tn.iteam.repos.UserRepository;
import tn.iteam.service.*;


import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService UserService;
    @Autowired
    private UserserviceImpl userserviceImpl;

    // GET : http://localhost:9090/api/users
    @GetMapping ("/users") public List<UserDetails> retriveAllusers() { return userRepository.findAll(); }



    // GET : http://localhost:9090/api/users
    @GetMapping("/users/v1")
    public ResponseEntity<List<UserDetails>> retrieveAllUsers() {
        List<UserDetails> allUsers = UserService.retriveAllusers();
        return ResponseEntity.status(HttpStatus.OK).body(allUsers);
    }


    // GET : http://localhost:9090/api/users/{id}
    @GetMapping("/users/{id}")
    public ResponseEntity<UserDetails> retrieveOneUser(@PathVariable Integer id) {
        return userRepository.findById(id)
                .map(user -> ResponseEntity.ok(user))
                .orElse(ResponseEntity.notFound().build());
    }

    // POST : http://localhost:9090/api/users
    @PostMapping("/users")
    public ResponseEntity<UserDetails> createUser(@RequestBody UserDetails user) {
        UserDetails savedUser = userRepository.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }


    @GetMapping("/users/v1/{id}")
    public ResponseEntity<UserDetails> retrieveOneUserv1(@PathVariable Integer id) {
        UserDetails userFound = UserService.retrieveOneUser(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(userFound);

    }
}
