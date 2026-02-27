package com.example.demo;
import com.example.demo.dto.UserResponse;
import com.example.demo.security.UserSession;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.web.HateoasPageableHandlerMethodArgumentResolver;
import org.springframework.data.web.PagedResourcesAssembler;


import java.util.Optional;

@SpringBootApplication
@EnableJpaAuditing
public class Demo1Application {

    private final UserSession userSession;

    public Demo1Application(UserSession userSession) {
        this.userSession = userSession;
    }

    public static void main(String[] args) {
        SpringApplication.run(Demo1Application.class, args);
    }

    @Bean
    public AuditorAware<Long> auditorAware() {
        return () -> Optional.ofNullable(userSession.getUserId());
    }

    @Bean(name = "userResponsePagedResourcesAssembler")
    public PagedResourcesAssembler<UserResponse> userResponsePagedResourcesAssembler(){
        return new PagedResourcesAssembler<>(new HateoasPageableHandlerMethodArgumentResolver(), null);
    }
}
