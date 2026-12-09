package org.myco_1.player.feature.user;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {
    private UserRepository userRepository;
    private UserService userService;

    @BeforeEach
    void setUp() {
        SessionRegistry sessionRegistry = mock(SessionRegistry.class);
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        userRepository = mock(UserRepository.class);

        userService = new UserService(
                sessionRegistry,
                userRepository,
                passwordEncoder
        );
    }

    @Test
    void returnsCorrectUser() {
        // Arrange
        Long userId = 1L;

        UserEntity mockUser = new UserEntity(
                "user1",
                Role.ADMIN,
                "password123"
        );

        ReflectionTestUtils.setField(mockUser, "id", userId);

        when(userRepository.findById(userId))
                .thenReturn(Optional.of(mockUser));

        // Act
        UserEntity user = userService.getUser(userId);

        // Assert
        assertNotNull(user);
        assertEquals(userId, user.getId());
        assertEquals("user1", user.getUsername());
        assertEquals(Role.ADMIN, user.getRole());
    }
}