package com.example.demo.restTemplateProject.service;

import com.example.demo.restTemplateProject.dto.UserDto;

import java.util.List;

public interface UserService {

    List<UserDto> getAllUsers();

    UserDto getUserById(Long id);
}
