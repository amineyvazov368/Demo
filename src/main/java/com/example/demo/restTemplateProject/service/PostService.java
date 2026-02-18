package com.example.demo.restTemplateProject.service;

import com.example.demo.restTemplateProject.dto.PostDto;

import java.util.List;

public interface PostService {

    List<PostDto> getAllPosts();

    PostDto getPostById(Long id);

    List<PostDto> getPostsByUserId(Long userId);
}
