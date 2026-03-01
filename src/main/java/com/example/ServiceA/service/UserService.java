package com.example.ServiceA.service;

import com.example.ServiceA.dto.UserRequestDTO;
import com.example.ServiceA.dto.UserResponseDTO;
import com.example.ServiceA.entity.UserEntity;
import com.example.ServiceA.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

//    public List<UserResponseDTO> getAllUsers() {
//        List<UserEntity> users= userRepository.findAll();
//        return users.stream().map(user -> new UserResponseDTO(
//                user.getId(), user.getName(), user.getEmail()))
//                .toList();
//    }

    public Page<UserResponseDTO> getAllUsers(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<UserEntity> users = userRepository.findAll(pageable);
        return users.map(user ->
                new UserResponseDTO(
                        user.getId(),
                        user.getName(),
                        user.getEmail()
                ));
    }

    public UserResponseDTO create(UserRequestDTO userRequestDTO) {
        UserEntity userEntity = new UserEntity();
        userEntity.setName(userRequestDTO.getName());
        userEntity.setEmail(userRequestDTO.getEmail());
        userRepository.save(userEntity);
        return new UserResponseDTO(userEntity.getId(), userEntity.getName(), userEntity.getEmail());
    }

    public UserResponseDTO getAllUsersById(Long id) {
        UserEntity userEntity= userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return new UserResponseDTO(userEntity.getId(), userEntity.getName(), userEntity.getEmail());
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
