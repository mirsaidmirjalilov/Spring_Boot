package com.example.demo.service;

import com.example.demo.entity_domain.Post;
import org.springframework.data.domain.Page;

import java.util.List;

public interface PostService {
    Page<Post> getAllPosts(Integer page, Integer size);

    List<Post> findPostsByUserId(Integer userId, String order);

    void deleteById(Integer id);

    Post create(Post post);

    Post update(Post post);
}
