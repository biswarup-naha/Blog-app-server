package com.biswarup.blogapp.controllers;

import com.biswarup.blogapp.dto.ApiResponse;
import com.biswarup.blogapp.dto.UserDTO;
import com.biswarup.blogapp.model.User;
import com.biswarup.blogapp.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserDTO>>> getAllUsers(){
        List<UserDTO> users = userService.getAllUsers();

         return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Users fetched",
                users
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO>> getUserById(@PathVariable String id){
        UserDTO user = userService.getUserById(Long.parseLong(id));
        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "User fetched",
                user
        ));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserDTO>> createUser(@RequestBody User user){
        UserDTO newUser = userService.createUser(user);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()        // gives /api/v1/user
                .path("/{id}")               // append /{id}
                .buildAndExpand(newUser.getId())
                .toUri();

        return ResponseEntity.created(location).body(new ApiResponse<>(
                true,
                "User created",
                newUser
        ));
    }

    @PutMapping
    public ResponseEntity<ApiResponse<UserDTO>> updateUser(@PathVariable String id,@RequestBody User user){
        UserDTO updatedUser=userService.updateUser(Long.parseLong(id), user);
        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "user updated",
                updatedUser
        ));
    }

    @PostMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deactivateUser(@PathVariable String id){
        userService.softDeleteUser(Long.parseLong(id));
        return ResponseEntity.ok(new ApiResponse<>(true, "user deleted", null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable String id){
        userService.hardDeleteUser(Long.parseLong(id));
        return ResponseEntity.noContent().build();
    }
}
