package com.example.demo;

import com.example.demo.entity_domain.Post;
import com.example.demo.repository.PostRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.net.URL;
import java.util.List;

@SpringBootApplication
public class Demo1Application {

    public static void main(String[] args) {
        SpringApplication.run(Demo1Application.class, args);
    }

    ApplicationRunner run(PostRepository postRepository, ObjectMapper objectMapper) {
        return args -> {
            URL url = new URL("https://jsonplaceholder.typicode.com/posts");
            List<Post> posts = objectMapper.readValue(url.openStream(), new TypeReference<List<Post>>() {
            });
            postRepository.saveAll(posts.stream().map(post -> Post.builder()
                    .userId(post.getUserId())
                    .title(post.getTitle())
                    .body(post.getBody())
                    .build()).toList());
            System.out.println("Posts saved to database: " + posts.size());
        };
    }
}
