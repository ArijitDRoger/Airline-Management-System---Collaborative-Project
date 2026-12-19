package com.airline.airlinemanagementsystem2.service;

import com.airline.airlinemanagementsystem2.dto.UpdateUserRequestDto;
import com.airline.airlinemanagementsystem2.dto.UserRequestDto;
import com.airline.airlinemanagementsystem2.dto.UserResponseDto;
import com.airline.airlinemanagementsystem2.entity.User;
import com.airline.airlinemanagementsystem2.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private User mapRequestDtoToUser(UserRequestDto user){
        User createUser = new User();
//        createUser.setId(user.getId());
        createUser.setName(user.getName());
        createUser.setEmail(user.getEmail());
        createUser.setPassword(user.getPassword());
        createUser.setRole(user.getRole());
        createUser.setDeleted(false);

        return createUser;
    }

    private UserResponseDto mapUserToResponse(User user){
        UserResponseDto userResponseDto = new UserResponseDto();
        userResponseDto.setId(user.getId());
        userResponseDto.setName(user.getName());
        userResponseDto.setRole(user.getRole());
        userResponseDto.setEmail(user.getEmail());

        return userResponseDto;
    }

    // Login user
    public UserResponseDto login(String email, String password) {
        Optional<User> found = userRepository.findByEmailAndDeletedIsFalse(email);
        if (found.isEmpty() || !found.get().getPassword().equals(password)) {
            return null;
        }
        return mapUserToResponse(found.get());
    }

    // create user
    public UserResponseDto createUser(UserRequestDto user){

        User convertedUser = mapRequestDtoToUser(user);

        userRepository.save(convertedUser);

        UserResponseDto userResponse = mapUserToResponse(convertedUser);

        return userResponse;
    }

    // get all user
    public List<UserResponseDto> getAllUsers(){
        List<User> users = userRepository.findByDeletedIsFalse();
        List<UserResponseDto> userResponseDtos = new ArrayList<>();

        for(User user : users){
            UserResponseDto userResponseDto = new UserResponseDto();
            userResponseDto.setId(user.getId());
            userResponseDto.setName(user.getName());
            userResponseDto.setEmail(user.getEmail());
            userResponseDto.setRole(user.getRole());

            userResponseDtos.add(userResponseDto);
        }

        return userResponseDtos;
    }

    // get user by id
    public UserResponseDto getUserById(int id){
        if(id <= 0){
            return null;
        }

        Optional<User> user = userRepository.findByIdAndDeletedIsFalse(id);
        if(user.isPresent()){
            UserResponseDto userResponseDto = new UserResponseDto();
            userResponseDto.setId(user.get().getId());
            userResponseDto.setName(user.get().getName());
            userResponseDto.setEmail(user.get().getEmail());
            userResponseDto.setRole(user.get().getRole());

            return userResponseDto;
        }
        return null;
    }

    // update user by id
    public UserResponseDto updateUser(UpdateUserRequestDto userUpdate, int id){
        if(id <= 0){
            return null;
        }
        Optional<User> findUser = userRepository.findByIdAndDeletedIsFalse(id);
        if(findUser.isEmpty()){
            return null;
        }
        User updateUser = findUser.get();

//        User user = new User();
        if (userUpdate.getName() != null) updateUser.setName(userUpdate.getName());
        if (userUpdate.getEmail() != null) updateUser.setEmail(userUpdate.getEmail());
        if (userUpdate.getPassword() != null) updateUser.setPassword(userUpdate.getPassword());
        if (userUpdate.getRole() != null) updateUser.setRole(userUpdate.getRole());

        UserResponseDto userResponseDto = mapUserToResponse(updateUser);

        userRepository.save(updateUser);

        return userResponseDto;
    }

    // delete user by id (HARD)
    public String deleteUserById(Long id){
        if(id <= 0){
            return null;
        }

        Optional<User> user = userRepository.findById(id);
        if(user == null){
            return "User is not present!";
        }

        userRepository.delete(user.get());
        return "User deleted!";
    }

    // delete user by id (SOFT)
    public String deleteUserSoftlyById(int id){
        if(id <= 0){
            return null;
        }

        Optional<User> user = userRepository.findByIdAndDeletedIsFalse(id);
        if(user == null){
            return "User is not present!";
        }

        user.get().setDeleted(true);
        userRepository.save(user.get());

        return "User deleted!";
    }
}
