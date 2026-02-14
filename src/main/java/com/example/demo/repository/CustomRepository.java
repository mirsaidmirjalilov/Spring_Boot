package com.example.demo.repository;

import com.example.demo.entity_domain.Post;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class CustomRepository {
    private final EntityManager manager;

    @Transactional
    public Post save(Post post) {
        if(post.getId()==null){
            manager.persist(post);
            return post;
        }
        return manager.merge(post);
    }
}
