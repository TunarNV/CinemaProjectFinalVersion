package com.example.cinemaprojectwithspring.service;

import com.example.cinemaprojectwithspring.model.response.UserResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserService {
    Page<UserResponseDTO> getAllUsers(Pageable pageable);
    void blockUser(Long id);
    UserResponseDTO getById(Long id);
}
