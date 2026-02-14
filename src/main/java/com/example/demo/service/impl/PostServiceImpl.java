package com.example.demo.service.impl;

import com.example.demo.entity_domain.Post;
import com.example.demo.repository.CustomRepository;
import com.example.demo.repository.PostRepository;
import com.example.demo.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;
    private final CustomRepository  customRepository;

    @Override
    public Page<Post> getAllPosts(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(page, size)
                .withSort(Sort.by(Sort.Direction.DESC, "id"));
        return postRepository.getAllPosts(pageable);
    }

    @Override
    public List<Post> findPostsByUserId(Integer userId, String order) {
        Sort sort = Sort.by(Sort.Direction.DESC, order == null ? "id" : order);
        return postRepository.getPostsByUserId(userId, sort);
    }

    @Override
    public void deleteById(Integer id) {
        postRepository.deleteById(id);
    }

    @Override
    public Post create(Post post) {
        return customRepository.save(post);
    }

    @Override
    public Post update(Post post) {
        return customRepository.save(post);
    }
}
