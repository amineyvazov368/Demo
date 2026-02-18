package com.example.demo.restTemplateProject.service;

import com.example.demo.restTemplateProject.dto.CommentDto;

import java.util.List;

public interface CommentService {

    List<CommentDto> getCommentsByPostId(Long postId);

    CommentDto getCommentById(Long id);
}
