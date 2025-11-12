package com.example.demo.service;

import com.example.demo.domain.dto.UserDTO;
import com.example.demo.domain.dto.UserResponseDTO;
import com.example.demo.domain.entity.User;

import java.util.List;

public interface UserService {

    /**
     * Retrieves all users from the system.
     *
     * @return A list of {@link UserResponseDTO} representing all registered users.
     */
    List<UserResponseDTO> getAllUsers();

    /**
     * Retrieves user details by their unique identifier.
     *
     * @param userId The unique ID of the user to retrieve.
     * @return A {@link UserResponseDTO} containing the user's details.
     */
    UserResponseDTO getUserById(Long userId);

    /**
     * Creates a new user in the system.
     *
     * @param userDTO The {@link UserDTO} object containing the new user's data.
     * @return A {@link UserResponseDTO} representing the created user.
     */
    UserDTO createUser(UserDTO userDTO);

    /**
     * Deletes a user from the system based on their unique identifier.
     *
     * @param userId The unique ID of the user to delete.
     */
    void deleteUser(Long userId);
}