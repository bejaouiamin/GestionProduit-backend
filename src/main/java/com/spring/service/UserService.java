package com.spring.service;

import com.spring.entites.User;
import com.spring.entites.UserUpdateRequest;
import com.spring.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Base64;


@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToDTO(user);
    }

    public User getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToDTO(user);
    }

    public User getUserByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToDTO(user);
    }

    public User updateUser(Long id, UserUpdateRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setFirstname(request.getFirstname());
        user.setLastname(request.getLastname());
        user.setCivilite(request.getCivilite());
        user.setAge(request.getAge());
        user.setActiviteProfessionnel(request.getActiviteProfessionnel());
        user.setAdresse(request.getAdresse());
        user.setCodePostal(request.getCodePostal());
        user.setVille(request.getVille());

        User updatedUser = userRepository.save(user);
        return mapToDTO(updatedUser);
    }

    public User updateProfilePicture(Long id, MultipartFile file) throws IOException {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPicture(file.getBytes());
        User updatedUser = userRepository.save(user);
        return mapToDTO(updatedUser);
    }

    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found");
        }
        userRepository.deleteById(id);
    }

    private User mapToDTO(User user) {


        return User.builder()
                .id(user.getId())
                .username(user.getUsername())
                .firstname(user.getFirstname())
                .lastname(user.getLastname())
                .email(user.getEmail())
                .civilite(user.getCivilite())
                .age(user.getAge())
                .activiteProfessionnel(user.getActiviteProfessionnel())
                .adresse(user.getAdresse())
                .codePostal(user.getCodePostal())
                .ville(user.getVille())
                .picture(null)
                .build();
    }



}
