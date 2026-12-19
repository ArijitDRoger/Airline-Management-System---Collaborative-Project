package com.airline.airlinemanagementsystem2.controller;

import com.airline.airlinemanagementsystem2.dto.LoginRequestDto;
import com.airline.airlinemanagementsystem2.dto.UpdateUserRequestDto;
import com.airline.airlinemanagementsystem2.dto.UserRequestDto;
import com.airline.airlinemanagementsystem2.dto.UserResponseDto;
import com.airline.airlinemanagementsystem2.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(
        origins = {"http://localhost:5173", "http://127.0.0.1:5173"},
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT,
                RequestMethod.PATCH, RequestMethod.DELETE, RequestMethod.OPTIONS}
)
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // login user
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDto request) {
        UserResponseDto user = userService.login(request.getEmail(), request.getPassword());
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Invalid email or password"));
        }
        return ResponseEntity.ok(user);
    }

    // create user
    @PostMapping("/create")
    public ResponseEntity<Map<String,Object>> createUser(@Valid @RequestBody UserRequestDto user){
        UserResponseDto createdUser = userService.createUser(user);

        if(createdUser == null){
            Map<String,Object> response = new HashMap<>();
            response.put("message","Not Accept Null Value!");
            response.put("User",user);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }

        Map<String,Object> response = new HashMap<>();
        response.put("message","User Added!");
        response.put("User",createdUser);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // get all user
    @GetMapping("getAll")
    public List<UserResponseDto> getAllUser(){
        return userService.getAllUsers();
    }

    // get user by id
    @GetMapping("/get/{id}")
    public ResponseEntity<Map<String,Object>> getUserById(@PathVariable int id){
        UserResponseDto getUser = userService.getUserById(id);

        if(getUser == null){
            Map<String,Object> response = new HashMap<>();
            response.put("message","User Not Fount!");
            response.put("User",getUser);

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        Map<String,Object> response = new HashMap<>();
        response.put("message","User Fetched!");
        response.put("User",getUser);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // update user by id
    @PatchMapping("/update/{id}")
    public ResponseEntity<Map<String,Object>> updateUser(@Valid @RequestBody UpdateUserRequestDto user, @PathVariable int id){
        UserResponseDto updatedUser = userService.updateUser(user, id);

        Map<String,Object> response = new HashMap<>();
        response.put("message","User Updated!");
        response.put("User",updatedUser);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // delete user by id (HARD)
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id){
        String message = userService.deleteUserById(id);

        return ResponseEntity.status(HttpStatus.OK).body(message);
    }

    // delete user by id (SOFT)
    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String> deleteUserSoftly(@PathVariable int id){
        String message = userService.deleteUserSoftlyById(id);

        return ResponseEntity.status(HttpStatus.OK).body(message);
    }
}
