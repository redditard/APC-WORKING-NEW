package com.vibecoding.tourism.core.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.verify;

import java.time.Instant;
import java.util.Optional;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.vibecoding.tourism.core.dto.auth.LoginRequest;
import com.vibecoding.tourism.core.dto.auth.RegisterRequest;
import com.vibecoding.tourism.core.model.User;
import com.vibecoding.tourism.core.model.UserRole;
import com.vibecoding.tourism.core.repository.UserRepository;
import com.vibecoding.tourism.core.security.JwtProperties;
import com.vibecoding.tourism.core.security.JwtService;
import com.vibecoding.tourism.core.security.UserPrincipal;
import com.vibecoding.tourism.core.service.exception.InvalidOperationException;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private AuthenticationManager authenticationManager;

    private JwtService jwtService;

    private AuthService authService;

    @BeforeEach
    void setUp() {
        JwtProperties properties = new JwtProperties();
    properties.setSecret("test-secret-key-for-jwt-tests-32-bytes!!");
        properties.setExpirationMillis(3600000);
        properties.setIssuer("test-issuer");
        jwtService = new JwtService(properties);
        authService = new AuthService(userRepository, passwordEncoder, authenticationManager, jwtService);
    }

    @Test
    void register_persistsNewUserAndReturnsToken() {
        RegisterRequest request = new RegisterRequest("traveler@example.com", "verysecret", "Traveler One", null,
                Set.of(UserRole.TOURIST));

        doReturn(Optional.empty()).when(userRepository).findByEmail(request.email());
        doReturn("hashed-secret").when(passwordEncoder).encode("verysecret");
        User saved = new User();
        saved.setId("user-123");
        saved.setEmail(request.email());
        saved.setRoles(Set.of(UserRole.TOURIST));
    doReturn(saved).when(userRepository).save(any(User.class));

        var response = authService.register(request);

    assertThat(response.token()).isNotBlank();
    assertThat(jwtService.extractUsername(response.token())).isEqualTo(request.email());
        assertThat(response.userId()).isEqualTo("user-123");
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(captor.capture());
        User persisted = captor.getValue();
        assertThat(persisted.getCreatedAt()).isNotNull();
        assertThat(persisted.getPassword()).isEqualTo("hashed-secret");
    }

    @Test
    void register_whenEmailExists_throws() {
        RegisterRequest request = new RegisterRequest("traveler@example.com", "verysecret", "Traveler One", null,
                Set.of(UserRole.TOURIST));
        doReturn(Optional.of(new User())).when(userRepository).findByEmail(request.email());
        assertThrows(InvalidOperationException.class, () -> authService.register(request));
    }

    @Test
    void login_authenticatesAndReturnsToken() {
        LoginRequest request = new LoginRequest("traveler@example.com", "verysecret");
        User user = new User();
        user.setId("user-123");
        user.setEmail(request.email());
        user.setRoles(Set.of(UserRole.TOURIST));

        UserPrincipal principal = new UserPrincipal(user);
    Authentication authResult = new UsernamePasswordAuthenticationToken(principal, null,
        principal.getAuthorities());

    doReturn(authResult).when(authenticationManager).authenticate(any(Authentication.class));
        doReturn(user).when(userRepository).save(any(User.class));

        var response = authService.login(request);

        assertThat(response.token()).isNotBlank();
        assertThat(jwtService.extractUsername(response.token())).isEqualTo(request.email());
        assertThat(response.userId()).isEqualTo("user-123");
        verify(userRepository).save(user);
        assertThat(user.getLastLoginAt()).isNotNull();
        assertThat(user.getLastLoginAt()).isBeforeOrEqualTo(Instant.now());
    }
}
