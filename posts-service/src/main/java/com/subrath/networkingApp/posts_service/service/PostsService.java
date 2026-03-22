package com.subrath.networkingApp.posts_service.service;

import com.subrath.networkingApp.posts_service.dto.PostCreateRequestDto;
import com.subrath.networkingApp.posts_service.dto.PostDto;
import com.subrath.networkingApp.posts_service.entity.Post;
import com.subrath.networkingApp.posts_service.exception.ResourceNotFoundException;
import com.subrath.networkingApp.posts_service.repository.PostsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PostsService {
    private final PostsRepository postsRepository;
    private final ModelMapper modelMapper;

    public PostDto createPost(PostCreateRequestDto postDto,Long userId) {
        Post post = modelMapper.map(postDto,Post.class);
        post.setUserId(userId);

        Post savedPost = postsRepository.save(post);
        return modelMapper.map(savedPost,PostDto.class);
    }

    public PostDto getPostById(Long postId) {
        log.debug("Retrieving post with ID: {}",postId);
        Post post = postsRepository.findById(postId).orElseThrow(() ->
                new ResourceNotFoundException("Post not found with id: "+postId));
        return modelMapper.map(post, PostDto.class);
    }
}
