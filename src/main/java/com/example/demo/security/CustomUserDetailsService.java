package com.example.demo.security;

import com.example.demo.entity_domain.AuthRole;
import com.example.demo.entity_domain.AuthUser;
import com.example.demo.repository.AuthPermissionRepository;
import com.example.demo.repository.AuthRoleRepository;
import com.example.demo.repository.AuthUserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final AuthUserRepository authUserRepository;
    private final AuthRoleRepository authRoleRepository;
    private final AuthPermissionRepository authPermissionRepository;

    public CustomUserDetailsService(AuthUserRepository authUserRepository, AuthRoleRepository authRoleRepository, AuthPermissionRepository authPermissionRepository) {
        this.authUserRepository = authUserRepository;
        this.authRoleRepository = authRoleRepository;
        this.authPermissionRepository = authPermissionRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AuthUser authUser = authUserRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User with username " + username + " not found"));

        var roles = authRoleRepository.findAuthRolesByUserId(Long.valueOf(authUser.getId()));
        for (AuthRole role : roles) {
            var permissions = authPermissionRepository.findAuthPermissionsByRoleId(Long.valueOf(role.getId()));
            role.setPermissions(permissions);
        }
        authUser.setRoles(roles);

        return new CustomUserDetails(authUser);
    }
}
